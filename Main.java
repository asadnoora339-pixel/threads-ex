<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<VBox xmlns:fx="http://javafx.com/fxml"
     fx:controller="Controllers.Controller"
      alignment="CENTER"
      spacing="20">

    <padding>
        <Insets top="20"
                right="20"
                bottom="20"
                left="20"/>
    </padding>

    <Label
        text="File Download Simulator"/>

    <Label
        fx:id="status1"
        text="File 1"/>

    <ProgressBar
        fx:id="pb1"
        prefWidth="350"/>

    <Label
        fx:id="status2"
        text="File 2"/>

    <ProgressBar
        fx:id="pb2"
        prefWidth="350"/>

    <Label
        fx:id="status3"
        text="File 3"/>

    <ProgressBar
        fx:id="pb3"
        prefWidth="350"/>

    <Button
        fx:id="btnStart"
        text="Start Download"
        onAction="#startDownload"/>

</VBox>
