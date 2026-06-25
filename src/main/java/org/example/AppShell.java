package org.example;

import net.thevpc.nuts.text.*;
import net.thevpc.nuts.io.*;

public class AppShell {

    private final XHashtable table; // takes a string/string entry only
    private final XHashtableDrawer drawer;
    private boolean running = true; // once it becomes false we exit the application

    public AppShell(XHashtable table) {
        this.table = table;
        this.drawer = new XHashtableDrawer(table);

        // XHashtable create the actual table and makes the operations (MODEL THE M IN MVC )
        //XHashtableDrawer is for printing in the console ( VIEW THE V IN MVC )
    }

    public void run() {
        printWelcome(); // a simple printed msg to welcome user :) executes once that is why it is outside the while loop
        while (running) { // will loop until we enter exit
            NOut.print(NMsg.ofC("##:6:> #")); // mimics the regular style of a shell prompt (> #blablablabla)
            NOut.flush();// just in case there is stuff left the buffer
            String line = NIn.readLine(); // read the input that the used provides VERYY IMPORTANT
            if (line == null) break; // if they don't write anything
            handleCommand(line.trim());// removes any white space ( exp 5488      jhon --> 5488 jhon )
        }
    }

    private void printWelcome() {
        NOut.println(NMsg.ofNtf("##:4:=== XHashtable Interactive Console ===#"));
        NOut.println(NMsg.ofC("##:7:Type 'help' to see available commands.#"));
    }

    private void handleCommand(String line) {
        if (line.isEmpty()) return;
        String[] parts = line.split("\\s+"); //[add,54855,hollow]
        String cmd = parts[0].toLowerCase(); // takes in the commend ( add / delete ... )

        switch (cmd) {
            /*case "add":
                if (parts.length < 3) {
                    NOut.println(NMsg.ofC("##:1:Usage: add <key> <value>#")); // a parameter is missing --> wrong usage
                } else {
                    table.Xadd(parts[1], parts[2]); // add
                    NOut.println(NMsg.ofC("##:2:Added: %s = %s#", parts[1], parts[2])); // show what we have done
                    drawer.draw(); // print the table
                }
                break;

            case "delete":
                if (parts.length < 2) {
                    NOut.println(NMsg.ofC("##:1:Usage: delete <key>#"));
                } else {
                    table.Xdelete(parts[1]);
                    NOut.println(NMsg.ofC("##:3:Deleted key: %s#", parts[1]));
                    drawer.draw();
                }
                break;

            case "find":
                if (parts.length < 2) {
                    NOut.println(NMsg.ofC("##:1:Usage: find <key>#"));
                } else {
                    String value = table.Xget(parts[1]);
                    if (value != null) {
                        NOut.println(NMsg.ofC("##:2:Found: %s = %s#", parts[1], value));
                    } else {
                        NOut.println(NMsg.ofC("##:8:Key not found: %s#", parts[1]));
                    }
                }
                break;*/
            case "add":
                if (parts.length < 3) {
                    NOut.println(NMsg.ofStyledError("Usage: add <key> <value>"));
                } else {
                    table.Xadd(parts[1], parts[2]);
                    NOut.println(NMsg.ofStyledSuccess(String.format("Added: %s = %s", parts[1], parts[2])));
                    drawer.draw();
                }
                break;

            case "delete":
                if (parts.length < 2) {
                    NOut.println(NMsg.ofStyledError("Usage: delete <key>"));
                } else {
                    table.Xdelete(parts[1]);
                    NOut.println(NMsg.ofStyledWarn(String.format("Deleted key: %s", parts[1])));
                    drawer.draw();
                }
                break;

            case "find":
                if (parts.length < 2) {
                    NOut.println(NMsg.ofStyledError("Usage: find <key>"));
                } else {
                    String value = table.Xget(parts[1]);
                    if (value != null) {
                        NOut.println(NMsg.ofStyledSuccess(String.format("Found: %s = %s", parts[1], value)));
                    } else {
                        NOut.println(NMsg.ofStyledInfo(String.format("Key not found: %s", parts[1])));
                    }
                }
                break;

            case "draw":
            case "show":
                drawer.draw();
                break;

            case "help":
                printHelp();
                break;

            case "exit":
            case "quit":
                NOut.println(NMsg.ofC("##:6:Goodbye!#"));
                running = false; // exit the loop and end the program
                break;

            default:
                NOut.println(NMsg.ofC("##:1:Unknown command: %s (type 'help')#", cmd)); // in case the user types something wrong
        }
    }

    private void printHelp() {
        NOut.println(NMsg.ofC("##:4:Available commands:#"));
        NOut.println(NMsg.ofC("##:7:  add <key> <value>  - insert a key/value pair#"));
        NOut.println(NMsg.ofC("##:7:  delete <key>        - remove a key#"));
        NOut.println(NMsg.ofC("##:7:  find <key>          - look up a key#"));
        NOut.println(NMsg.ofC("##:7:  draw / show         - redraw the table#"));
        NOut.println(NMsg.ofC("##:7:  help                - show this help#"));
        NOut.println(NMsg.ofC("##:7:  exit / quit         - leave the app#"));
    }
}



