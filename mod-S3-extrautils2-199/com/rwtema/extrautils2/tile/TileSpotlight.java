// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.asm.Lighting;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.blocks.BlockSpotlight;
import java.util.Arrays;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.Chunk;
import com.rwtema.extrautils2.utils.helpers.LightMathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import com.rwtema.extrautils2.lighting.ILight;

public class TileSpotlight extends TilePower implements ILight
{
    public static final int range = 78;
    public static final int range_side = 32;
    public static final int range_back = 1;
    public static final float POWER = 4.0f;
    public static HashMap<EnumFacing, float[]> baseNormals;
    public float[] normal;
    
    private static void initNormals() {
        (TileSpotlight.baseNormals = new HashMap<EnumFacing, float[]>()).put(EnumFacing.DOWN, new float[] { 0.0f, -1.0f, 0.0f });
        TileSpotlight.baseNormals.put(EnumFacing.UP, new float[] { 0.0f, 1.0f, 0.0f });
        final float sqr2 = (float)Math.sqrt(0.5);
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final float[] normal = { facing.func_82601_c() * sqr2, -sqr2, facing.func_82599_e() * sqr2 };
            TileSpotlight.baseNormals.put(facing, normal);
        }
    }
    
    @Override
    public float getPower() {
        return 4.0f;
    }
    
    @Override
    public World getLightWorld() {
        return this.field_145850_b;
    }
    
    @Override
    public float getLightOffset(final BlockPos p, final EnumSkyBlock type) {
        if (!this.active) {
            return 0.0f;
        }
        if (this.normal == null) {
            final Chunk chunk = this.field_145850_b.func_175726_f(this.field_174879_c);
            if (chunk == null) {
                return 0.0f;
            }
            this.normal = this.getBaseNormal(chunk.func_177435_g(this.field_174879_c));
        }
        final float foreDist = 1.0f + this.normal[0] * (p.func_177958_n() - this.field_174879_c.func_177958_n()) + this.normal[1] * (p.func_177956_o() - this.field_174879_c.func_177956_o()) + this.normal[2] * (p.func_177952_p() - this.field_174879_c.func_177952_p());
        if (foreDist <= 0.0f) {
            return 0.0f;
        }
        final float sideDist = this.dist(p.func_177958_n() - this.field_174879_c.func_177958_n() - foreDist * this.normal[0], p.func_177956_o() - this.field_174879_c.func_177956_o() - foreDist * this.normal[1], p.func_177952_p() - this.field_174879_c.func_177952_p() - foreDist * this.normal[2]);
        float mH = 1.0f - LightMathHelper.approxSqrt(foreDist * foreDist + sideDist * sideDist, 6084.0f);
        if (mH < 0.0f) {
            return 0.0f;
        }
        mH *= 1.0f - sideDist / (0.5f + foreDist) / 2.0f;
        if (mH < 0.0f) {
            return 0.0f;
        }
        return Math.min(mH * 16.0f, 16.0f);
    }
    
    private float dist(final float a, final float b, final float c) {
        return MathHelper.func_76129_c(a * a + b * b + c * c);
    }
    
    public float sqr(final float a) {
        return a * a;
    }
    
    @Override
    public EnumSkyBlock[] getLightType() {
        return new EnumSkyBlock[] { EnumSkyBlock.BLOCK };
    }
    
    @Override
    public void onPowerChanged() {
        this.markForUpdate();
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        packet.writeBoolean(this.active);
        if (this.normal != null) {
            packet.writeBoolean(true);
            for (final float v : this.normal) {
                packet.writeFloat(v);
            }
        }
        else {
            packet.writeBoolean(false);
        }
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final boolean b = packet.readBoolean();
        final float[] prevNormal = (float[])((this.normal != null) ? ((float[])this.normal.clone()) : null);
        if (packet.readBoolean()) {
            this.normal = new float[3];
            for (int i = 0; i < this.normal.length; ++i) {
                this.normal[i] = packet.readFloat();
            }
        }
        else {
            this.normal = null;
        }
        if (b != this.active || !Arrays.equals(prevNormal, this.normal)) {
            BlockSpotlight.worldModelCache.remove(this);
            BlockSpotlight.renderModelCache.remove(this);
            this.active = b;
            this.updateLight();
        }
    }
    
    private void updateLight() {
        this.field_145850_b.func_147458_c(this.field_174879_c.func_177958_n() - 78, this.field_174879_c.func_177956_o() - 78, this.field_174879_c.func_177952_p() - 78, this.field_174879_c.func_177958_n() + 78, this.field_174879_c.func_177956_o() + 78, this.field_174879_c.func_177952_p() + 78);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        this.writeNormal(compound);
        return compound;
    }
    
    protected void writeNormal(final NBTTagCompound compound) {
        if (this.normal != null) {
            final NBTTagCompound normal = NBTHelper.getOrInitTagCompound(compound, "Normal");
            normal.func_74776_a("NormalX", this.normal[0]);
            normal.func_74776_a("NormalY", this.normal[1]);
            normal.func_74776_a("NormalZ", this.normal[2]);
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.readNormal(compound);
    }
    
    protected void readNormal(final NBTTagCompound compound) {
        if (compound.func_150297_b("Normal", 10)) {
            this.normal = new float[3];
            final NBTTagCompound normalTag = compound.func_74775_l("Normal");
            this.normal[0] = normalTag.func_74760_g("NormalX");
            this.normal[1] = normalTag.func_74760_g("NormalY");
            this.normal[2] = normalTag.func_74760_g("NormalZ");
        }
        else {
            this.normal = null;
        }
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        Lighting.unregister(this, this.getLightMap());
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        Lighting.unregister(this, this.getLightMap());
        if (this.field_145850_b.field_72995_K) {
            this.updateLight();
        }
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        Lighting.register(this, this.getLightMap());
    }
    
    protected WeakHashMap<World, HashMap<EnumSkyBlock, Set<ILight>>> getLightMap() {
        return Lighting.plusLights;
    }
    
    public float[] getBaseNormal(final IBlockState state) {
        if (this.normal == null) {
            if (state == null) {
                return TileSpotlight.baseNormals.get(EnumFacing.DOWN).clone();
            }
            final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
            this.normal = TileSpotlight.baseNormals.get(facing).clone();
        }
        return this.normal;
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
        this.normal = null;
        this.updateNormal(state, placer);
    }
    
    public void updateNormal(final IBlockState state, final EntityLivingBase placer) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL);
        Vec3d lookVec = placer.func_70040_Z();
        lookVec = lookVec.func_72432_b();
        if (this.normal != null) {
            final double v = lookVec.func_72430_b(new Vec3d((double)this.normal[0], (double)this.normal[1], (double)this.normal[2]));
            if (v > 0.995) {
                lookVec = new Vec3d(-lookVec.field_72450_a, -lookVec.field_72448_b, -lookVec.field_72449_c);
            }
        }
        final double v = lookVec.func_72430_b(new Vec3d(facing.func_176730_m()));
        if (v < 0.75) {
            this.normal = new float[] { (float)lookVec.field_72450_a, (float)lookVec.field_72448_b, (float)lookVec.field_72449_c };
        }
        else {
            this.normal = TileSpotlight.baseNormals.get(facing);
        }
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        if (this.isValidPlayer(playerIn)) {
            return false;
        }
        this.updateNormal(state, (EntityLivingBase)playerIn);
        this.markForUpdate();
        return true;
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    static {
        initNormals();
    }
}
