// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.foci;

import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.EntityUtils;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import thaumcraft.api.casters.IFocusElement;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.casters.Trajectory;
import thaumcraft.api.casters.NodeSetting;
import thaumcraft.api.casters.FocusNode;
import thaumcraft.common.items.casters.foci.FocusMediumTouch;

public class FocusMediumTouchCompat extends FocusMediumTouch
{
    protected FocusMediumTouch wrapped;
    
    public FocusMediumTouchCompat(final FocusMediumTouch toWrap) {
        this.wrapped = toWrap;
        this.initialize();
    }
    
    public boolean canSupply(final FocusNode.EnumSupplyType type) {
        return this.wrapped.canSupply(type);
    }
    
    public NodeSetting[] createSettings() {
        return (NodeSetting[])((this.wrapped != null) ? this.wrapped.createSettings() : null);
    }
    
    public boolean execute(final Trajectory trajectory) {
        this.wrapped.setPackage(this.getPackage());
        return this.wrapped.execute(trajectory);
    }
    
    public Aspect getAspect() {
        return this.wrapped.getAspect();
    }
    
    public int getComplexity() {
        return this.wrapped.getComplexity();
    }
    
    public String getKey() {
        return this.wrapped.getKey();
    }
    
    public float getPowerMultiplier() {
        return this.wrapped.getPowerMultiplier();
    }
    
    public String getResearch() {
        return this.wrapped.getResearch();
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
    
    public boolean hasIntermediary() {
        return this.wrapped.hasIntermediary();
    }
    
    public boolean isExclusive() {
        return this.wrapped.isExclusive();
    }
    
    public void setParent(final FocusNode parent) {
        this.wrapped.setParent(parent);
        super.setParent(parent);
    }
    
    public RayTraceResult[] supplyTargets() {
        if (this.getPackage().getCaster() instanceof EntityPlayer) {
            return this.wrapped.supplyTargets();
        }
        if (this.getParent() == null) {
            return new RayTraceResult[0];
        }
        final ArrayList<RayTraceResult> targets = new ArrayList<RayTraceResult>();
        for (final Trajectory sT : this.getParent().supplyTrajectories()) {
            Vec3d end = sT.direction.func_72432_b();
            RayTraceResult ray = EntityUtils.getPointedEntityRay(this.getPackage().world, (Entity)this.getPackage().getCaster(), sT.source, end, 0.25, 4.0, 0.25f, false);
            if (ray == null) {
                end = end.func_186678_a(4.0);
                end = end.func_178787_e(sT.source);
                ray = this.getPackage().world.func_72933_a(sT.source, end);
            }
            if (ray != null) {
                targets.add(ray);
            }
        }
        return targets.toArray(new RayTraceResult[0]);
    }
    
    public Trajectory[] supplyTrajectories() {
        if (this.getPackage().getCaster() instanceof EntityPlayer) {
            return this.wrapped.supplyTrajectories();
        }
        if (this.getParent() == null) {
            return new Trajectory[0];
        }
        final Trajectory[] supplied = this.getParent().supplyTrajectories();
        final Trajectory[] trajectories = new Trajectory[supplied.length];
        for (int i = 0; i < supplied.length; ++i) {
            final Trajectory sT = supplied[i];
            Vec3d end = sT.direction.func_72432_b();
            RayTraceResult ray = EntityUtils.getPointedEntityRay(this.getPackage().world, (Entity)this.getPackage().getCaster(), sT.source, end, 0.25, 4.0, 0.25f, false);
            if (ray == null) {
                end = end.func_186678_a(4.0);
                end = end.func_178787_e(sT.source);
                ray = this.getPackage().world.func_72933_a(sT.source, end);
                if (ray != null) {
                    end = ray.field_72307_f;
                }
            }
            else if (ray.field_72308_g != null) {
                end = end.func_186678_a(sT.source.func_72438_d(ray.field_72308_g.func_174791_d()));
                end = end.func_178787_e(sT.source);
            }
            trajectories[i] = new Trajectory(end, sT.direction.func_72432_b());
        }
        return trajectories;
    }
    
    public FocusNode.EnumSupplyType[] willSupply() {
        return this.wrapped.willSupply();
    }
}
