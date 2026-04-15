// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.stats;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.stats.StatBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.StatBasic;

public enum Stats
{
    ItemsInserted, 
    ItemsExtracted, 
    TurnedCranks;
    
    private StatBasic stat;
    
    public void addToPlayer(final EntityPlayer player, final int howMany) {
        player.func_71064_a((StatBase)this.stat, howMany);
    }
    
    public static void register() {
        for (final Stats s : values()) {
            if (s.stat == null) {
                (s.stat = new StatBasic("stat.ae2." + s.name(), (ITextComponent)new TextComponentTranslation("stat.ae2." + s.name(), new Object[0]))).func_75971_g();
            }
        }
    }
}
