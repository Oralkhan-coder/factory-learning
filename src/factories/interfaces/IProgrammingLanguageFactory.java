package factories.interfaces;

import products.interfaces.ProgrammingLanguage;

public interface IProgrammingLanguageFactory {
    ProgrammingLanguage createProgrammingLanguage(String name);
}
