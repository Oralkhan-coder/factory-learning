package factories;

import factories.interfaces.IProgrammingLanguageFactory;
import products.model.compileds.Golang;
import products.model.compileds.Java;
import products.interfaces.ProgrammingLanguage;

public class CompiledIProgrammingLanguageFactory implements IProgrammingLanguageFactory {
    @Override
    public ProgrammingLanguage createProgrammingLanguage(String name) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Programming language name is empty");
        }

        switch(name) {
            case "Golang":
                return new Golang(name);
            case "Java":
                return new Java(name);
            default:
                throw new IllegalArgumentException("There are no any Programming Language with name: " + name);
        }
    }
}
