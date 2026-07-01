package org.biojunit.gui;

import org.biojunit.DnaSequence;

import java.net.URL;
import java.util.Objects;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public final class DnaSequenceBuilderApp extends Application {
    private final TextArea sequenceInput = new TextArea();
    private final TextField reverseComplementOutput = new TextField();
    private final Label lengthValue = new Label("0");
    private final Label gcContentValue = new Label("0.0%");
    private final Label statusLabel = new Label("Build a DNA sequence using A, C, G, and T.");

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("app-shell");
        root.setTop(buildHeader());
        root.setCenter(buildWorkspace());
        root.setBottom(buildStatusBar());

        Scene scene = new Scene(root, 760, 520);
        scene.getStylesheets().add(stylesheetUrl().toExternalForm());

        stage.setTitle("BioJUnit DNA Sequence Builder");
        stage.setMinWidth(640);
        stage.setMinHeight(460);
        stage.setScene(scene);
        stage.show();

        updateSequenceDetails();
    }

    private VBox buildHeader() {
        Label title = new Label("DNA Sequence Builder");
        title.getStyleClass().add("title");

        Label subtitle = new Label("Compose, validate, and inspect simple DNA sequences.");
        subtitle.getStyleClass().add("subtitle");

        VBox header = new VBox(4, title, subtitle);
        header.getStyleClass().add("header");
        return header;
    }

    private VBox buildWorkspace() {
        configureSequenceInput();

        VBox editorPanel = new VBox(10, new Label("Sequence"), sequenceInput, buildBaseButtons(), buildActionButtons());
        editorPanel.getStyleClass().add("panel");
        VBox.setVgrow(sequenceInput, Priority.ALWAYS);

        GridPane metrics = buildMetricsPanel();

        Label reverseComplementLabel = new Label("Reverse Complement");
        reverseComplementOutput.setEditable(false);
        reverseComplementOutput.getStyleClass().add("output");

        VBox analysisPanel = new VBox(10, metrics, reverseComplementLabel, reverseComplementOutput);
        analysisPanel.getStyleClass().add("panel");

        VBox workspace = new VBox(14, editorPanel, analysisPanel);
        workspace.setPadding(new Insets(18));
        VBox.setVgrow(editorPanel, Priority.ALWAYS);
        return workspace;
    }

    private void configureSequenceInput() {
        sequenceInput.setPromptText("Example: ATGCCGTTA");
        sequenceInput.setWrapText(true);
        sequenceInput.textProperty().addListener((observable, oldValue, newValue) -> {
            String normalized = newValue.toUpperCase().replaceAll("\\s+", "");
            if (!newValue.equals(normalized)) {
                sequenceInput.setText(normalized);
                sequenceInput.positionCaret(normalized.length());
                return;
            }

            updateSequenceDetails();
        });
    }

    private HBox buildBaseButtons() {
        HBox buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER_LEFT);

        for (String base : new String[] { "A", "C", "G", "T" }) {
            Button button = new Button(base);
            button.getStyleClass().addAll("base-button", "base-" + base.toLowerCase());
            button.setOnAction(event -> appendBase(base));
            buttons.getChildren().add(button);
        }

        return buttons;
    }

    private HBox buildActionButtons() {
        Button backspace = new Button("Backspace");
        backspace.setOnAction(event -> removeLastBase());

        Button clear = new Button("Clear");
        clear.setOnAction(event -> sequenceInput.clear());

        Button sample = new Button("Sample");
        sample.setOnAction(event -> sequenceInput.setText("ATGCCGTTAACG"));

        HBox actions = new HBox(10, backspace, clear, sample);
        actions.setAlignment(Pos.CENTER_LEFT);
        return actions;
    }

    private GridPane buildMetricsPanel() {
        GridPane metrics = new GridPane();
        metrics.getStyleClass().add("metrics");
        metrics.setHgap(18);
        metrics.setVgap(8);

        metrics.add(new Label("Length"), 0, 0);
        metrics.add(lengthValue, 1, 0);
        metrics.add(new Label("GC Content"), 0, 1);
        metrics.add(gcContentValue, 1, 1);

        return metrics;
    }

    private HBox buildStatusBar() {
        HBox statusBar = new HBox(statusLabel);
        statusBar.getStyleClass().add("status-bar");
        statusBar.setAlignment(Pos.CENTER_LEFT);
        return statusBar;
    }

    private void appendBase(String base) {
        sequenceInput.appendText(base);
    }

    private void removeLastBase() {
        String current = sequenceInput.getText();
        if (!current.isEmpty()) {
            sequenceInput.setText(current.substring(0, current.length() - 1));
            sequenceInput.positionCaret(sequenceInput.getText().length());
        }
    }

    private void updateSequenceDetails() {
        String bases = sequenceInput.getText();
        lengthValue.setText(String.valueOf(bases.length()));

        if (bases.isEmpty()) {
            gcContentValue.setText("0.0%");
            reverseComplementOutput.clear();
            statusLabel.setText("Build a DNA sequence using A, C, G, and T.");
            statusLabel.getStyleClass().remove("error");
            return;
        }

        try {
            DnaSequence sequence = new DnaSequence(bases);
            gcContentValue.setText(String.format("%.1f%%", sequence.gcContent() * 100));
            reverseComplementOutput.setText(sequence.reverseComplement().bases());
            statusLabel.setText("Valid DNA sequence.");
            statusLabel.getStyleClass().remove("error");
        } catch (IllegalArgumentException exception) {
            gcContentValue.setText("-");
            reverseComplementOutput.clear();
            statusLabel.setText(exception.getMessage());
            if (!statusLabel.getStyleClass().contains("error")) {
                statusLabel.getStyleClass().add("error");
            }
        }
    }

    private URL stylesheetUrl() {
        return Objects.requireNonNull(
                getClass().getResource("/org/biojunit/gui/dna-builder.css"),
                "Missing DNA builder stylesheet."
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}
