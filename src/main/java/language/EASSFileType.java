package language;

import com.intellij.openapi.fileTypes.LanguageFileType;

import javax.swing.Icon;

public class EASSFileType extends LanguageFileType {

    public static final EASSFileType INSTANCE = new EASSFileType();

    private EASSFileType() { super(EASSLanguage.INSTANCE);}

    public String getName() { return "EASS File";}

    public String getDescription() { return "EASS language file";}

    public String getDefaultExtension() { return "eass";}

    public Icon getIcon() { return EASSIcons.FILE;}
}
