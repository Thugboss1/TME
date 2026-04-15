// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.tiles;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.world.ore.BlockCrystal;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import com.zeitheron.hammercore.utils.ItemStackUtil;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import thaumcraft.client.fx.FXDispatcher;
import thaumcraft.common.world.aura.AuraHandler;
import com.zeitheron.hammercore.utils.WorldUtil;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import com.zeitheron.hammercore.utils.FrictionRotator;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileCrystalBore extends TileSyncableTickable
{
    public int minCrystals;
    public final FrictionRotator rotator;
    public EnumFacing face;
    public EnumFacing oldFace;
    public int boring;
    
    public TileCrystalBore() {
        this.minCrystals = 1;
        this.rotator = new FrictionRotator();
        this.rotator.degree = new Random().nextFloat() * 360.0f;
        this.boring = 0;
    }
    
    public void tick() {
        this.rotator.friction = 0.25f;
        this.rotator.update();
        this.oldFace = this.face;
        this.face = WorldUtil.getFacing(this.loc.getState());
        if (this.canBore()) {
            final boolean isDraneable = AuraHandler.drainVis(this.field_145850_b, this.field_174879_c, 1.0f, true) >= 0.02f;
            if (isDraneable) {
                ++this.boring;
                this.rotator.speedup(0.5f);
                AuraHandler.drainVis(this.field_145850_b, this.field_174879_c, 0.02f, false);
                if (this.field_145850_b.field_72995_K && this.atTickRate(3)) {
                    final int i = 4;
                    final double j = 0.8;
                    for (int a = 0; a < i; ++a) {
                        double x = this.func_174877_v().func_177958_n() - this.face.func_82601_c() / 1.6 + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.02500000037252903;
                        double y = this.func_174877_v().func_177956_o() - this.face.func_96559_d() / 1.6 + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.02500000037252903;
                        double z = this.func_174877_v().func_177952_p() - this.face.func_82599_e() / 1.6 + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.02500000037252903;
                        FXDispatcher.INSTANCE.drawCurlyWisp(x + this.face.func_82601_c() / 2.0, y + this.face.func_96559_d() / 2.0, z + this.face.func_82599_e() / 2.0, this.face.func_82601_c() / 25.0 * j + this.field_145850_b.field_73012_v.nextGaussian() * 0.0032999999821186066, this.face.func_96559_d() / 25.0 * j + this.field_145850_b.field_73012_v.nextGaussian() * 0.0032999999821186066, this.face.func_82599_e() / 25.0 * j + this.field_145850_b.field_73012_v.nextGaussian() * 0.0032999999821186066, 0.5f, 0.25f, 0.75f, 1.0f, 0.25f, (EnumFacing)null, 1, 0, a % 3 * 2);
                        x = this.func_174877_v().func_177958_n() - this.face.func_82601_c() / 1.6 + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.02500000037252903;
                        y = this.func_174877_v().func_177956_o() - this.face.func_96559_d() / 1.6 + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.02500000037252903;
                        z = this.func_174877_v().func_177952_p() - this.face.func_82599_e() / 1.6 + 0.5 + this.field_145850_b.field_73012_v.nextGaussian() * 0.02500000037252903;
                        FXDispatcher.INSTANCE.drawCurlyWisp(x, y, z, this.face.func_82601_c() / 25.0f * (float)j + this.field_145850_b.field_73012_v.nextGaussian() * 0.0020000000949949026, this.face.func_96559_d() / 25.0f * (float)j + this.field_145850_b.field_73012_v.nextGaussian() * 0.0020000000949949026, this.face.func_82599_e() / 25.0f * (float)j + this.field_145850_b.field_73012_v.nextGaussian() * 0.0020000000949949026, 0.25f, this.field_145850_b.field_73012_v.nextFloat(), this.field_145850_b.field_73012_v.nextFloat(), this.field_145850_b.field_73012_v.nextFloat(), 0.5f, (EnumFacing)null, 1, 0, 1 + a % 3 * 2);
                    }
                    if (this.atTickRate(3)) {
                        SoundUtil.playSoundEffect(this.loc, "thaumcraft:grind", 0.5f, 1.0f, SoundCategory.BLOCKS);
                    }
                }
            }
            if (this.boring >= 100) {
                this.boring = 0;
                ItemStack bored = this.bore();
                if (!bored.func_190926_b()) {
                    final EnumFacing of = this.face.func_176734_d();
                    final BlockPos opos = this.field_174879_c.func_177972_a(of);
                    if (!(bored = ItemStackUtil.inject(bored, this.field_145850_b.func_175625_s(opos), this.face)).func_190926_b()) {
                        final Random rand = this.field_145850_b.field_73012_v;
                        if (!this.field_145850_b.field_72995_K) {
                            final EntityItem ei = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5 + of.func_82601_c() * 0.6, this.field_174879_c.func_177956_o() + 0.5 + of.func_96559_d() * 0.6, this.field_174879_c.func_177952_p() + 0.5 + of.func_82599_e() * 0.6, bored.func_77946_l());
                            ei.field_70159_w = of.func_82601_c() * rand.nextDouble() * 0.35;
                            ei.field_70181_x = of.func_96559_d() * rand.nextDouble() * 0.35;
                            ei.field_70179_y = of.func_82599_e() * rand.nextDouble() * 0.35;
                            this.field_145850_b.func_72838_d((Entity)ei);
                        }
                    }
                }
                this.sendChangesToNearby();
            }
        }
    }
    
    public boolean canBore() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177972_a(this.face));
        return this.getLocation().getRedstone() == 0 && state.func_177230_c() instanceof BlockCrystal && (int)state.func_177229_b((IProperty)BlockCrystal.SIZE) >= this.minCrystals;
    }
    
    public ItemStack bore() {
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c.func_177972_a(this.face));
        final int co;
        if (state.func_177230_c() instanceof BlockCrystal && (co = (int)state.func_177229_b((IProperty)BlockCrystal.SIZE)) >= this.minCrystals - 1) {
            state = state.func_177226_a((IProperty)BlockCrystal.SIZE, (Comparable)(co - 1));
            this.field_145850_b.func_175656_a(this.field_174879_c.func_177972_a(this.face), state);
            if (!this.field_145850_b.field_72995_K) {
                SoundUtil.playSoundEffect(this.field_145850_b, SoundsTC.crystal.getRegistryName().toString(), this.field_174879_c, 0.3f, 0.8f, SoundCategory.BLOCKS);
            }
            return AspectUtil.crystalEssence(((BlockCrystal)state.func_177230_c()).aspect);
        }
        return ItemStack.field_190927_a;
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("MinCrystals", this.minCrystals);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.minCrystals = nbt.func_74762_e("MinCrystals");
    }
}
