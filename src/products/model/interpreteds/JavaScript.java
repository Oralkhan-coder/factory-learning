package products.model.interpreteds;

import products.interfaces.ProgrammingLanguage;

public class JavaScript extends ProgrammingLanguage {

    public JavaScript() {
    }

    public JavaScript(String name) {
        super(name);
    }

    @Override
    public void consoleLog() {
        System.out.println(this.name + " is Interpreted Programming Language");
    }
}
