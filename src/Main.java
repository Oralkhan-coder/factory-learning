import factories.CompiledIProgrammingLanguageFactory;
import factories.InterpretedIProgrammingLanguageFactory;
import factories.interfaces.IProgrammingLanguageFactory;
import products.interfaces.ProgrammingLanguage;

public class Main {
    public static void main(String[] args) {
        IProgrammingLanguageFactory factory = new CompiledIProgrammingLanguageFactory();
        IProgrammingLanguageFactory factory2 = new InterpretedIProgrammingLanguageFactory();
        ProgrammingLanguage golang =  factory.createProgrammingLanguage("Golang");
        ProgrammingLanguage ruby =  factory2.createProgrammingLanguage("Ruby");

        golang.consoleLog();
        ruby.consoleLog();

        ruby.createString("String Variable");
        System.out.println(ruby.getStringVariable());
    }
}