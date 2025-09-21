package products.model.interpreteds;

import products.interfaces.ProgrammingLanguage;

public class Ruby extends ProgrammingLanguage {

    public Ruby() {
    }

    public Ruby(String name) {
        super(name);
    }

    @Override
    public void consoleLog() {
        System.out.println(this.name + " is Interpreted Programming Language");
    }
}
