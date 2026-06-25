package org.example;
import net.thevpc.nuts.Nuts;
import net.thevpc.nuts.app.NApp;
import net.thevpc.nuts.app.NAppDefinition;
import net.thevpc.nuts.app.NAppInstaller;
import net.thevpc.nuts.app.NAppRunner;
import net.thevpc.nuts.core.NWorkspace;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@NAppDefinition
public class Main {

    public static void main(String[] args) {//Nuts.openWorkspace("--color=always").share()
        NApp.builder(args).run();
         }
    @NAppRunner
    public void run (){
        XHashtable table = new XHashtable(8, 0.75f);
        AppShell shell = new AppShell(table);
        shell.run();
    }

}
