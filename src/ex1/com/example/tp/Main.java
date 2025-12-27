package ex1.com.example.tp;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
//        TextReader.readLines("inpt.txt");
        TextReader.readLines("input.txt");
        TextWriter.copyWithSummary("input.txt","output.txt");
    }
}
