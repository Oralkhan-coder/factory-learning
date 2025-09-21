package products.interfaces;

public abstract class ProgrammingLanguage {
    private String stringVar;
    protected String name;

    public ProgrammingLanguage() {}

    public ProgrammingLanguage(String name) {
        this.name = name;
    }

    public abstract void consoleLog();

    public void createString(String stringVar) {
        this.stringVar = stringVar;
    }

    public String getStringVariable() {
        return this.stringVar;
    }
}
