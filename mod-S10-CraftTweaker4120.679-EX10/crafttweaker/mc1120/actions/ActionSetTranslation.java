// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import crafttweaker.mc1120.game.MCGame;
import crafttweaker.mc1120.util.CraftTweakerPlatformUtils;
import crafttweaker.IAction;

public class ActionSetTranslation implements IAction
{
    private final String lang;
    private final String key;
    private final String text;
    
    public ActionSetTranslation(final String lang, final String key, final String text) {
        this.lang = lang;
        this.key = key;
        this.text = text;
    }
    
    @Override
    public void apply() {
        if (this.lang == null || CraftTweakerPlatformUtils.isLanguageActive(this.lang)) {
            MCGame.getTRANSLATIONS().put(this.key, this.text);
        }
    }
    
    @Override
    public String describe() {
        return "Setting localization for the key: " + this.key + " to " + this.text;
    }
}
