// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.text.TextComponentBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.minions.IMinion;

public class MinionHelper
{
    public static boolean isLordPlayer(@Nullable final IMinion m) {
        return m != null && m.getLord() instanceof IFactionPlayer;
    }
    
    public static boolean isLordSafe(@Nonnull final IMinion m, @Nullable final Entity e) {
        final IMinionLord l = m.getLord();
        return l != null && l.getRepresentingEntity().equals((Object)e);
    }
    
    public static boolean isLordSafe(@Nullable final EntityLivingBase e, @Nonnull final IMinionLord l) {
        return e != null && e instanceof IMinion && l.equals(((IMinion)e).getLord());
    }
    
    public static boolean isLordSafe(@Nullable final IMinion m, @Nullable final IMinionLord l) {
        return m != null && l != null && l.equals(m.getLord());
    }
    
    public static void sendMessageToLord(final IMinion m, final String... message) {
        if (message == null || message.length < 1) {
            return;
        }
        final IMinionLord l = m.getLord();
        if (l != null && l.getRepresentingEntity() instanceof EntityPlayer) {
            final EntityLivingBase entity = (EntityLivingBase)entity(m);
            ITextComponent c1;
            if (entity.func_145818_k_()) {
                c1 = (ITextComponent)new TextComponentString(entity.func_95999_t());
            }
            else {
                c1 = (ITextComponent)new TextComponentTranslation("text.vampirism.minion", new Object[0]);
            }
            c1.func_150258_a(": ");
            c1.func_150256_b().func_150238_a(TextFormatting.GREEN);
            TextComponentBase c2;
            if (message[0].startsWith("\\")) {
                c2 = (TextComponentBase)new TextComponentString(message[0].replace("\\", ""));
            }
            else {
                c2 = (TextComponentBase)new TextComponentTranslation(message[0], new Object[0]);
            }
            for (int i = 1; i < message.length; ++i) {
                if (message[i].startsWith("\\")) {
                    c2.func_150257_a((ITextComponent)new TextComponentString(message[i].replace("\\", "")));
                }
                else {
                    c2.func_150257_a((ITextComponent)new TextComponentTranslation(message[i], new Object[0]));
                }
            }
            c1.func_150257_a((ITextComponent)c2);
            c2.func_150256_b().func_150238_a(TextFormatting.WHITE);
            l.getRepresentingEntity().func_145747_a(c1);
        }
    }
    
    public static EntityCreature entity(@Nonnull final IMinion minion) {
        try {
            return (EntityCreature)minion;
        }
        catch (final ClassCastException e) {
            VampirismMod.log.e("Minion", "All classes that implement IMinion have to extend EntityCreature. %s does not. This is a implementation fault.", minion.getClass());
            throw e;
        }
    }
}
