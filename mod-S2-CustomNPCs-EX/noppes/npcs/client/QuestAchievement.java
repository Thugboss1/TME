// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.stats.StatBasic;

public class QuestAchievement extends StatBasic
{
    public String description;
    public String message;
    
    public QuestAchievement(final String message, final String description) {
        super("", (ITextComponent)new TextComponentTranslation(message, new Object[0]));
        this.description = description;
        this.message = message;
    }
}
