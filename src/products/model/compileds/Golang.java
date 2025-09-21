package products.model.compileds;

import products.interfaces.ProgrammingLanguage;

public class Golang extends ProgrammingLanguage {

    public Golang() {}

    public Golang(String name) {
        super(name);
    }

    @Override
    public void consoleLog() {
        System.out.println(this.name + " is Compiled Programming Language");
    }
}
