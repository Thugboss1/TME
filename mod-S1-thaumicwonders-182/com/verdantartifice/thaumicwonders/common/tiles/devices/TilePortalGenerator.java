// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.entity.IEntityLivingData;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;
import thaumcraft.common.entities.monster.EntityEldritchGuardian;
import thaumcraft.common.entities.monster.EntityInhabitedZombie;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityPigZombie;
import thaumcraft.common.entities.monster.EntityWisp;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketLocalizedMessage;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import thaumcraft.api.aura.AuraHelper;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import thaumcraft.common.tiles.devices.TileStabilizer;
import net.minecraft.util.math.BlockPos;
import thaumcraft.client.fx.FXDispatcher;
import java.awt.Color;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.IBlockEnabled;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.Entity;
import com.verdantartifice.thaumicwonders.common.entities.EntityVoidPortal;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.common.lib.utils.RandomItemChooser;
import java.util.List;
import java.text.DecimalFormat;
import thaumcraft.api.items.IGogglesDisplayExtended;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TilePortalGenerator extends TileTW implements ITickable, IGogglesDisplayExtended
{
    protected static DecimalFormat decFormatter;
    protected static List<RandomItemChooser.Item> instabilityEvents;
    protected static List<RandomItemChooser.Item> spawnEvents;
    protected static List<RandomItemChooser.Item> subvertEvents;
    protected int linkX;
    protected int linkY;
    protected int linkZ;
    protected int linkDim;
    protected float stability;
    protected int sparkCounter;
    protected int ticksExisted;
    protected boolean lastEnabled;
    protected float lastStabilityIncrease;
    protected float lastStabilityDecrease;
    
    public TilePortalGenerator() {
        this.linkX = 0;
        this.linkY = 0;
        this.linkZ = 0;
        this.linkDim = 0;
        this.stability = 0.0f;
        this.sparkCounter = 0;
        this.ticksExisted = 0;
        this.lastEnabled = true;
        this.lastStabilityIncrease = 0.0f;
        this.lastStabilityDecrease = 0.0f;
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.linkX = compound.func_74762_e("linkX");
        this.linkY = compound.func_74762_e("linkY");
        this.linkZ = compound.func_74762_e("linkZ");
        this.linkDim = compound.func_74762_e("linkDim");
        this.stability = compound.func_74760_g("stability");
        this.lastStabilityIncrease = compound.func_74760_g("lastStabilityIncrease");
        this.lastStabilityDecrease = compound.func_74760_g("lastStabilityDecrease");
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        compound.func_74768_a("linkX", this.linkX);
        compound.func_74768_a("linkY", this.linkY);
        compound.func_74768_a("linkZ", this.linkZ);
        compound.func_74768_a("linkDim", this.linkDim);
        compound.func_74776_a("stability", this.stability);
        compound.func_74776_a("lastStabilityIncrease", this.lastStabilityIncrease);
        compound.func_74776_a("lastStabilityDecrease", this.lastStabilityDecrease);
        return super.writeToTileNBT(compound);
    }
    
    public void setLink(final int linkX, final int linkY, final int linkZ, final int linkDim) {
        this.linkX = linkX;
        this.linkY = linkY;
        this.linkZ = linkZ;
        this.linkDim = linkDim;
    }
    
    public void setStability(final float stability) {
        if (stability > 100.0f) {
            this.stability = 100.0f;
        }
        else if (stability < -100.0f) {
            this.stability = -100.0f;
        }
        else {
            this.stability = stability;
        }
    }
    
    public float getStability() {
        return this.stability;
    }
    
    public Stability getStabilityLevel() {
        if (this.stability >= 50.0f) {
            return Stability.VERY_STABLE;
        }
        if (this.stability >= 0.0f) {
            return Stability.STABLE;
        }
        if (this.stability >= -25.0f) {
            return Stability.UNSTABLE;
        }
        return Stability.VERY_UNSTABLE;
    }
    
    public void spawnPortal() {
        if (!this.field_145850_b.field_72995_K) {
            final double posX = this.field_174879_c.func_177984_a().func_177958_n() + 0.5;
            final double posY = this.field_174879_c.func_177984_a().func_177956_o();
            final double posZ = this.field_174879_c.func_177984_a().func_177952_p() + 0.5;
            final EntityVoidPortal portal = new EntityVoidPortal(this.field_145850_b);
            portal.func_70107_b(posX, posY, posZ);
            portal.setLinkX(this.linkX);
            portal.setLinkY(this.linkY);
            portal.setLinkZ(this.linkZ);
            portal.setLinkDim(this.linkDim);
            this.field_145850_b.func_72838_d((Entity)portal);
        }
    }
    
    public void despawnPortal(final boolean playSound) {
        if (!this.field_145850_b.field_72995_K) {
            final EntityVoidPortal portal = this.getActivePortal();
            if (portal != null) {
                portal.func_70106_y();
                if (playSound) {
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundsTC.shock, SoundCategory.BLOCKS, 1.0f, (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.2f + 1.0f);
                }
            }
        }
    }
    
    protected EntityVoidPortal getActivePortal() {
        final AxisAlignedBB bb = new AxisAlignedBB(this.field_174879_c.func_177984_a());
        final List<EntityVoidPortal> portalList = this.field_145850_b.func_72872_a((Class)EntityVoidPortal.class, bb);
        return (portalList.size() > 0) ? portalList.get(0) : null;
    }
    
    protected boolean isPortalActive() {
        return this.getActivePortal() != null;
    }
    
    public void onLoad() {
        super.onLoad();
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.lastEnabled = (boolean)state.func_177229_b((IProperty)IBlockEnabled.ENABLED);
    }
    
    public void func_73660_a() {
        ++this.sparkCounter;
        ++this.ticksExisted;
        if (this.field_145850_b.field_72995_K && this.sparkCounter == 20) {
            BlockPos sourcePos = this.field_174879_c.func_177984_a();
            if (this.field_145850_b.field_73012_v.nextInt() % 2 == 0) {
                sourcePos = sourcePos.func_177968_d();
            }
            if (this.field_145850_b.field_73012_v.nextInt() % 2 == 0) {
                sourcePos = sourcePos.func_177974_f();
            }
            final Color color = new Color(Aspect.FLUX.getColor());
            final float r = color.getRed() / 255.0f;
            final float g = color.getGreen() / 255.0f;
            final float b = color.getBlue() / 255.0f;
            FXDispatcher.INSTANCE.drawLightningFlash((double)sourcePos.func_177958_n(), (double)sourcePos.func_177956_o(), (double)sourcePos.func_177952_p(), r, g, b, 1.0f, 2.5f);
            this.sparkCounter -= 20 + this.field_145850_b.field_73012_v.nextInt(80);
        }
        if (!this.field_145850_b.field_72995_K) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            final boolean enabled = (boolean)state.func_177229_b((IProperty)IBlockEnabled.ENABLED);
            if (enabled != this.lastEnabled) {
                if (enabled && !this.isPortalActive()) {
                    this.spawnPortal();
                }
                else if (!enabled && this.isPortalActive()) {
                    this.despawnPortal(true);
                }
            }
            this.lastEnabled = enabled;
            final float lastStability = this.stability;
            final boolean active = this.isPortalActive();
            if (this.ticksExisted % 120 == 0) {
                this.lastStabilityIncrease = 0.0f;
                this.lastStabilityDecrease = 0.0f;
                if (active) {
                    for (final BlockPos.MutableBlockPos mbp : BlockPos.func_177975_b(this.field_174879_c.func_177982_a(-8, -8, -8), this.field_174879_c.func_177982_a(8, 8, 8))) {
                        final TileEntity tile = this.field_145850_b.func_175625_s((BlockPos)mbp);
                        if (tile instanceof TileStabilizer) {
                            final TileStabilizer stabilizer = (TileStabilizer)tile;
                            if (this.getStabilityLevel() == Stability.VERY_STABLE || !stabilizer.mitigate(1)) {
                                continue;
                            }
                            this.lastStabilityIncrease += 0.75f;
                            this.setStability(this.stability + 0.75f);
                            stabilizer.func_70296_d();
                            stabilizer.syncTile(false);
                            if (stabilizer.getEnergy() == 0) {
                                break;
                            }
                            continue;
                        }
                    }
                    final List<EntityVoidPortal> portals = this.field_145850_b.func_72872_a((Class)EntityVoidPortal.class, new AxisAlignedBB(this.field_174879_c.func_177984_a()).func_186662_g(16.0));
                    if (portals.size() > 0) {
                        this.lastStabilityDecrease = 0.04f * portals.size() * portals.size();
                        this.setStability(this.stability - this.lastStabilityDecrease);
                    }
                }
            }
            if (this.stability != lastStability) {
                this.func_70296_d();
                this.syncTile(false);
            }
            if (active && this.ticksExisted % 600 == 0 && this.getStability() < 0.0f && this.field_145850_b.field_73012_v.nextInt(1000) < Math.abs(this.getStability())) {
                this.executeInstabilityEvent();
            }
        }
    }
    
    protected void executeInstabilityEvent() {
        if (TilePortalGenerator.instabilityEvents.size() <= 0) {
            return;
        }
        final RandomItemChooser ric = new RandomItemChooser();
        final InstabilityEventEntry event = (InstabilityEventEntry)ric.chooseOnWeight((List)TilePortalGenerator.instabilityEvents);
        if (event == null) {
            return;
        }
        if (this.stability >= event.requiredInstability) {
            return;
        }
        switch (event.eventId) {
            case 0: {
                this.fluxBurst();
                break;
            }
            case 1: {
                this.spawnInvader();
                break;
            }
            case 2: {
                this.subvertPortal();
                break;
            }
            default: {
                ThaumicWonders.LOGGER.warn("Unexpected instability event ID {}", (Object)event.eventId);
                break;
            }
        }
    }
    
    protected void fluxBurst() {
        final float amount = (float)Math.sqrt(Math.abs(this.stability));
        AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, amount, true);
    }
    
    protected void spawnInvader() {
        if (TilePortalGenerator.spawnEvents.size() <= 0) {
            return;
        }
        final RandomItemChooser ric = new RandomItemChooser();
        final InstabilityEventEntry event = (InstabilityEventEntry)ric.chooseOnWeight((List)TilePortalGenerator.spawnEvents);
        if (event == null) {
            return;
        }
        if (this.stability >= event.requiredInstability) {
            return;
        }
        final BlockPos portalPos = this.field_174879_c.func_177984_a();
        int count = 0;
        switch (event.eventId) {
            case 0: {
                count = 1 + (int)Math.floor(Math.abs(this.getStability()) / 20.0f);
                break;
            }
            case 1: {
                count = 1 + (int)Math.floor(Math.abs(this.getStability()) / 30.0f);
                break;
            }
            case 2: {
                count = 1 + (int)Math.floor(Math.abs(this.getStability()) / 40.0f);
                break;
            }
            case 3: {
                count = 1;
                break;
            }
            case 4: {
                count = 1;
                break;
            }
            default: {
                ThaumicWonders.LOGGER.warn("Unexpected spawn event ID {}", (Object)event.eventId);
                return;
            }
        }
        boolean spawned = false;
        for (int i = 0; i < count; ++i) {
            final EntityLiving entity = this.getInvader(event.eventId);
            entity.func_70012_b(portalPos.func_177958_n() + this.field_145850_b.field_73012_v.nextGaussian() * 3.0, portalPos.func_177956_o() + this.field_145850_b.field_73012_v.nextGaussian() * 3.0, portalPos.func_177952_p() + this.field_145850_b.field_73012_v.nextGaussian() * 3.0, 0.0f, 0.0f);
            if (entity.func_70601_bi() && this.field_145850_b.func_72838_d((Entity)entity)) {
                spawned = true;
            }
        }
        if (spawned) {
            PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketLocalizedMessage("event.void_portal.invader"), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 16.0));
        }
    }
    
    protected EntityLiving getInvader(final int type) {
        switch (type) {
            case 0: {
                return (EntityLiving)new EntityWisp(this.field_145850_b);
            }
            case 1: {
                return (EntityLiving)new EntityPigZombie(this.field_145850_b);
            }
            case 2: {
                return (EntityLiving)new EntityEnderman(this.field_145850_b);
            }
            case 3: {
                return (EntityLiving)new EntityInhabitedZombie(this.field_145850_b);
            }
            case 4: {
                return (EntityLiving)new EntityEldritchGuardian(this.field_145850_b);
            }
            default: {
                ThaumicWonders.LOGGER.warn("No invader known for type {}", (Object)type);
                return null;
            }
        }
    }
    
    protected void subvertPortal() {
        if (TilePortalGenerator.subvertEvents.size() <= 0) {
            return;
        }
        final RandomItemChooser ric = new RandomItemChooser();
        final InstabilityEventEntry event = (InstabilityEventEntry)ric.chooseOnWeight((List)TilePortalGenerator.subvertEvents);
        if (event == null) {
            return;
        }
        if (this.stability >= event.requiredInstability) {
            return;
        }
        switch (event.eventId) {
            case 0: {
                final EntityCultistPortalLesser lesserPortal = new EntityCultistPortalLesser(this.field_145850_b);
                lesserPortal.func_70107_b(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.0, this.field_174879_c.func_177952_p() + 0.5);
                this.despawnPortal(false);
                lesserPortal.func_180482_a(this.field_145850_b.func_175649_E(new BlockPos((Entity)lesserPortal)), (IEntityLivingData)null);
                this.field_145850_b.func_72838_d((Entity)lesserPortal);
                PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketLocalizedMessage("event.void_portal.subvert.lesser_crimson"), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 16.0));
                break;
            }
            case 1: {
                final EntityFluxRift rift = new EntityFluxRift(this.field_145850_b);
                rift.setRiftSeed(this.field_145850_b.field_73012_v.nextInt());
                rift.func_70012_b(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, (float)this.field_145850_b.field_73012_v.nextInt(360), 0.0f);
                final double size = Math.sqrt(2.0f * Math.abs(this.getStability()) * 3.0f);
                this.despawnPortal(false);
                if (this.field_145850_b.func_72838_d((Entity)rift)) {
                    rift.setRiftSize((int)size);
                }
                PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketLocalizedMessage("event.void_portal.subvert.flux_rift"), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 16.0));
                break;
            }
            default: {
                ThaumicWonders.LOGGER.warn("Unexpected subversion event ID {}", (Object)event.eventId);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public String[] getIGogglesText() {
        return new String[] { TextFormatting.BOLD + I18n.func_135052_a("stability." + this.getStabilityLevel().name(), new Object[0]), TextFormatting.GOLD + "" + TextFormatting.ITALIC + TilePortalGenerator.decFormatter.format(this.lastStabilityIncrease) + " " + I18n.func_135052_a("stability.gain", new Object[0]), TextFormatting.RED + "" + TextFormatting.ITALIC + TilePortalGenerator.decFormatter.format(this.lastStabilityDecrease) + " " + I18n.func_135052_a("stability.loss", new Object[0]) };
    }
    
    static {
        TilePortalGenerator.decFormatter = new DecimalFormat("#######.##");
        TilePortalGenerator.instabilityEvents = new ArrayList<RandomItemChooser.Item>();
        TilePortalGenerator.spawnEvents = new ArrayList<RandomItemChooser.Item>();
        TilePortalGenerator.subvertEvents = new ArrayList<RandomItemChooser.Item>();
        TilePortalGenerator.instabilityEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(0, 60, 0.0f));
        TilePortalGenerator.instabilityEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(1, 35, 0.0f));
        TilePortalGenerator.instabilityEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(2, 5, -50.0f));
        TilePortalGenerator.spawnEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(0, 40, 0.0f));
        TilePortalGenerator.spawnEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(1, 30, -20.0f));
        TilePortalGenerator.spawnEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(2, 20, -40.0f));
        TilePortalGenerator.spawnEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(3, 7, -60.0f));
        TilePortalGenerator.spawnEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(4, 3, -80.0f));
        TilePortalGenerator.subvertEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(0, 75, -50.0f));
        TilePortalGenerator.subvertEvents.add((RandomItemChooser.Item)new InstabilityEventEntry(1, 25, -75.0f));
    }
    
    public enum Stability
    {
        VERY_STABLE, 
        STABLE, 
        UNSTABLE, 
        VERY_UNSTABLE;
    }
    
    protected static class InstabilityEventEntry implements RandomItemChooser.Item
    {
        public int eventId;
        public int weight;
        public float requiredInstability;
        
        protected InstabilityEventEntry(final int eventId, final int weight, final float reqInstability) {
            this.eventId = eventId;
            this.weight = weight;
            this.requiredInstability = reqInstability;
        }
        
        public double getWeight() {
            return this.weight;
        }
    }
}
