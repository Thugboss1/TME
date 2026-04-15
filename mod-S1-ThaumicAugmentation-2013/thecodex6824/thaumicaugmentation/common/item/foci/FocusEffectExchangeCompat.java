// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.foci;

import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import thaumcraft.api.casters.IFocusElement;
import thaumcraft.common.lib.events.ServerEvents;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.casters.ICaster;
import net.minecraft.item.ItemStack;
import thaumcraft.api.casters.Trajectory;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.casters.NodeSetting;
import thaumcraft.api.casters.FocusNode;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.items.casters.foci.FocusEffectExchange;

public class FocusEffectExchangeCompat extends FocusEffectExchange
{
    protected FocusEffectExchange wrapped;
    
    public FocusEffectExchangeCompat(final FocusEffectExchange toWrap) {
        this.wrapped = toWrap;
        this.initialize();
    }
    
    public String getResearch() {
        return this.wrapped.getResearch();
    }
    
    public String getKey() {
        return this.wrapped.getKey();
    }
    
    public Aspect getAspect() {
        return this.wrapped.getAspect();
    }
    
    public int getComplexity() {
        return this.wrapped.getComplexity();
    }
    
    public boolean canSupply(final FocusNode.EnumSupplyType arg0) {
        return this.wrapped.canSupply(arg0);
    }
    
    public NodeSetting[] createSettings() {
        return (NodeSetting[])((this.wrapped != null) ? this.wrapped.createSettings() : null);
    }
    
    public boolean execute(final RayTraceResult target, final Trajectory trajectory, final float finalPower, final int something) {
        if (target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return false;
        }
        ItemStack casterStack = ItemStack.field_190927_a;
        if (this.getPackage().getCaster().func_184614_ca() != null && this.getPackage().getCaster().func_184614_ca().func_77973_b() instanceof ICaster) {
            casterStack = this.getPackage().getCaster().func_184614_ca();
        }
        else if (this.getPackage().getCaster().func_184592_cb() != null && this.getPackage().getCaster().func_184592_cb().func_77973_b() instanceof ICaster) {
            casterStack = this.getPackage().getCaster().func_184592_cb();
        }
        if (casterStack.func_190926_b()) {
            return false;
        }
        final boolean silk = this.wrapped.getSettingValue("silk") > 0;
        final int fortune = this.wrapped.getSettingValue("fortune");
        if (this.getPackage().getCaster() instanceof EntityPlayer && ((ICaster)casterStack.func_77973_b()).getPickedBlock(casterStack) != null && !((ICaster)casterStack.func_77973_b()).getPickedBlock(casterStack).func_190926_b()) {
            ServerEvents.addSwapper(this.getPackage().world, target.func_178782_a(), (Object)this.getPackage().world.func_180495_p(target.func_178782_a()), ((ICaster)casterStack.func_77973_b()).getPickedBlock(casterStack), true, 0, (EntityPlayer)this.getPackage().getCaster(), true, false, 8038177, true, silk, fortune, ServerEvents.DEFAULT_PREDICATE, 0.25f + (silk ? 0.25f : 0.0f) + fortune * 0.1f);
        }
        return true;
    }
    
    public float getDamageForDisplay(final float finalPower) {
        return this.wrapped.getDamageForDisplay(finalPower);
    }
    
    public float getPowerMultiplier() {
        return this.wrapped.getPowerMultiplier();
    }
    
    public IFocusElement.EnumUnitType getType() {
        return this.wrapped.getType();
    }
    
    public String getUnlocalizedName() {
        return this.wrapped.getUnlocalizedName();
    }
    
    public String getUnlocalizedText() {
        return this.wrapped.getUnlocalizedText();
    }
    
    public boolean isExclusive() {
        return this.wrapped.isExclusive();
    }
    
    public void onCast(final Entity caster) {
        this.wrapped.onCast(caster);
    }
    
    public void renderParticleFX(final World world, final double x, final double y, final double z, final double vx, final double vy, final double vz) {
        this.wrapped.renderParticleFX(world, x, y, z, vx, vy, vz);
    }
    
    public void setParent(final FocusNode parent) {
        this.wrapped.setParent(parent);
    }
    
    public RayTraceResult[] supplyTargets() {
        return this.wrapped.supplyTargets();
    }
    
    public Trajectory[] supplyTrajectories() {
        return this.wrapped.supplyTrajectories();
    }
    
    public FocusNode.EnumSupplyType[] willSupply() {
        return this.wrapped.willSupply();
    }
}
