// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.capability;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.List;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thaumcraft.api.casters.ICaster;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.augment.Augment;

public class AugmentCasterVisBattery extends Augment
{
    protected boolean syncNeeded;
    protected float vis;
    
    public float getMaxVis() {
        return 40.0f;
    }
    
    public float getVis() {
        return this.vis;
    }
    
    public void setVis(final float newVis) {
        this.vis = newVis;
        this.syncNeeded = true;
    }
    
    @Override
    public boolean canBeAppliedToItem(final ItemStack augmentable) {
        return augmentable.func_77973_b() instanceof ICaster;
    }
    
    @Override
    public boolean isCompatible(final ItemStack otherAugment) {
        return otherAugment.func_77973_b() != TAItems.AUGMENT_VIS_BATTERY;
    }
    
    @Override
    public boolean onCastPre(final ItemStack caster, final FocusWrapper focusPackage, final Entity user) {
        final float difference = AuraHelper.getVis(user.func_130014_f_(), user.func_180425_c()) - focusPackage.getVisCost();
        if (difference < 0.0f) {
            final float extract = Math.min(-difference, this.vis);
            this.vis -= extract;
            focusPackage.setVisCost(focusPackage.getVisCost() - extract);
            this.syncNeeded = true;
        }
        return false;
    }
    
    @Override
    public boolean onTick(final Entity user) {
        final float max = this.getMaxVis();
        if (!user.func_130014_f_().field_72995_K && user.func_130014_f_().func_82737_E() % 10L == 0L && this.vis < max) {
            final float inAura = AuraHelper.getVis(user.func_130014_f_(), user.func_180425_c());
            if (inAura > AuraHelper.getAuraBase(user.func_130014_f_(), user.func_180425_c()) * 0.75f) {
                final float input = Math.min(max - this.vis, Math.min(inAura, 1.0f));
                this.vis += AuraHelper.drainVis(user.func_130014_f_(), user.func_180425_c(), input, false);
                this.syncNeeded = true;
            }
        }
        return false;
    }
    
    @Override
    public boolean shouldSync() {
        final boolean sync = this.syncNeeded;
        this.syncNeeded = false;
        return sync;
    }
    
    @Override
    public boolean hasAdditionalAugmentTooltip() {
        return true;
    }
    
    @Override
    public void appendAdditionalAugmentTooltip(final List<String> tooltip) {
        tooltip.add(new TextComponentString(new TextComponentTranslation("tc.charge", new Object[0]).func_150254_d() + " " + Math.round(this.vis)).func_150255_a(new Style().func_150238_a(TextFormatting.YELLOW)).func_150254_d());
    }
    
    @Override
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74776_a("vis", this.vis);
        return tag;
    }
    
    @Override
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.vis = nbt.func_74760_g("vis");
    }
}
