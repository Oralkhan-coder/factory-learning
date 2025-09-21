package factories;

import factories.interfaces.IProgrammingLanguageFactory;
import products.interfaces.ProgrammingLanguage;
import products.model.compileds.Java;
import products.model.interpreteds.JavaScript;
import products.model.interpreteds.Python;
import products.model.interpreteds.Ruby;

public class InterpretedIProgrammingLanguageFactory implements IProgrammingLanguageFactory {
    @Override
    public ProgrammingLanguage createProgrammingLanguage(String name) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Programming language name is empty");
        }

        switch(name) {
            case "Python":
                return new Python(name);
            case "JavaScript":
                return new JavaScript(name);
            case "Ruby":
                return new Ruby(name);
            default:
                throw new IllegalArgumentException("There are no any Programming Language with name: " + name);
        }
    }
}
