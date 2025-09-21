package products.model.compileds;

import products.interfaces.ProgrammingLanguage;

public class Java extends ProgrammingLanguage {

    public Java() {}

    public Java(String name) {
        super(name);
    }

    @Override
    public void consoleLog() {
        System.out.println(this.name + " is Compiled Programming Language");
    }
}
