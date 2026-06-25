package org.example;

import java.util.List;
import net.thevpc.nuts.text.*;
import net.thevpc.nuts.io.*;

public class XHashtableDrawer {

    private XHashtable table; // creates table

    public XHashtableDrawer(XHashtable table) {
        this.table = table;
    }

    public void draw() {
        int capacity = table.getCapacity(); // get the hashtable's max capacity ( total size)
        for (int i = 0; i < capacity; i++) {
            List<String> contents = table.getBucketContents(i);// get the content
            drawBucket(i, contents); // print it
        }
    }

    private void drawBucket(int index, List<String> contents) { // takes the index and the list of content as parameters
        if (contents.isEmpty()) {
            NOut.println(NMsg.ofC("##:8:[%2d] (empty)#", index)); // prints into console with a color coded 8 (white? idk) if empty
        } else if (contents.size() == 1) {
            NOut.println(NMsg.ofC("##:2:[%2d] %s#", index, contents.get(0))); // same this if there is one element with a different color
        } else {
            String joined = String.join(" -> ", contents);
            NOut.println(NMsg.ofC("##:3:[%2d] COLLISION x%d: %s#", index, contents.size(), joined));// in case of a collision also with a different color
        }
    }
}