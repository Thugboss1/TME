// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import codechicken.nei.util.LogHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

public class OptionOpenGui extends OptionButton
{
    public final Class<? extends GuiScreen> guiClass;
    
    public OptionOpenGui(final String name, final Class<? extends GuiScreen> guiClass) {
        super(name, null, name, null);
        this.guiClass = guiClass;
    }
    
    @Override
    public boolean onClick(final int button) {
        try {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)this.guiClass.getConstructor(Option.class).newInstance(this));
        }
        catch (final Exception e) {
            LogHelper.errorError("Unable to open gui class: " + this.guiClass.getName() + " from option " + this.fullName(), e);
        }
        return true;
    }
}
