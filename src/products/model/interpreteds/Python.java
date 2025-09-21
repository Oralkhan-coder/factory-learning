package products.model.interpreteds;

import products.interfaces.ProgrammingLanguage;

public class Python extends ProgrammingLanguage {

    public Python() {
    }

    public Python(String name) {
        super(name);
    }

    @Override
    public void consoleLog() {
        System.out.println(this.name + " is Interpreted Programming Language");
    }
}
