package app;

import domain.Mission;
import parser.MissionParser;
import parser.MissionParserFactory;
import io.MissionPrinter;
import exception.MissionParsingException;

import java.nio.file.Path;
import java.util.Scanner;

public class MissionAnalyzerApp {
    public static void main(String[] args) {
        MainFrame guiApp = new MainFrame();
        guiApp.start();
    }
}