package language;

import com.intellij.lang.Language;

public class EASSLanguage extends Language {
    public static final EASSLanguage INSTANCE = new EASSLanguage();

    private EASSLanguage() { super("EASS");}
}
