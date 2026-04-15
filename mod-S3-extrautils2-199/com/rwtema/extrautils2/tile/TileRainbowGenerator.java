// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.api.machine.XUMachineGenerators;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import java.awt.Color;
import javax.vecmath.Tuple4f;
import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import com.rwtema.extrautils2.utils.MCTimer;
import javax.vecmath.Vector4f;
import javax.vecmath.Matrix4f;
import java.util.Random;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import java.util.Iterator;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.machine.BlockMachine;
import com.rwtema.extrautils2.network.SpecialChat;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.machine.TileMachine;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.ArrayList;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.api.machine.Machine;
import com.rwtema.extrautils2.power.IPowerSubType;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import net.minecraft.util.ITickable;

public class TileRainbowGenerator extends TilePower implements ITickable, ITESRHook, IPowerSubType
{
    public static final int perTick = 25000000;
    public static final Machine[] GENERATORS;
    public static final ResourceLocation rainbowGenerators;
    static final Collection<ResourceLocation> rainbowGeneratorsCollection;
    public boolean providing;
    private int extractBuffer;
    public IEnergyStorage INFINISTORAGE;
    
    public TileRainbowGenerator() {
        this.extractBuffer = 0;
        this.INFINISTORAGE = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return 0;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                if (!TileRainbowGenerator.this.providing || maxExtract <= 0) {
                    return 0;
                }
                final int toExtract = Math.min(maxExtract, TileRainbowGenerator.this.extractBuffer);
                if (!simulate) {
                    TileRainbowGenerator.this.extractBuffer -= toExtract;
                }
                return toExtract;
            }
            
            public int getEnergyStored() {
                return TileRainbowGenerator.this.providing ? 25000000 : 0;
            }
            
            public int getMaxEnergyStored() {
                return 25000000;
            }
            
            public boolean canExtract() {
                return true;
            }
            
            public boolean canReceive() {
                return false;
            }
        };
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreqRaw(this.frequency);
        final Collection<IPower> s;
        if (freq == null || (s = freq.getSubTypes(TileRainbowGenerator.rainbowGenerators)) == null) {
            return true;
        }
        int n = 1;
        for (final IPower iPower : s) {
            if (iPower == this) {
                break;
            }
            ++n;
        }
        final ArrayList<Machine> missingGenerators = new ArrayList<Machine>();
        final ArrayList<Machine> unPoweredGenerators = new ArrayList<Machine>();
        final TObjectIntHashMap<Machine> numMissingGenerators = (TObjectIntHashMap<Machine>)new TObjectIntHashMap();
        for (final Machine generator : TileRainbowGenerator.GENERATORS) {
            final Collection<TileMachine> subTypes = freq.getSubTypes(generator.location);
            Label_0252: {
                if (subTypes == null) {
                    missingGenerators.add(generator);
                }
                else {
                    int k = 0;
                    for (final TileMachine subType : subTypes) {
                        if (subType.isProcessing() && ++k >= n) {
                            break Label_0252;
                        }
                    }
                    numMissingGenerators.put((Object)generator, n - k);
                    unPoweredGenerators.add(generator);
                }
            }
        }
        if (missingGenerators.isEmpty() && unPoweredGenerators.isEmpty()) {
            SpecialChat.sendChat(playerIn, Lang.chat("The Generator Spectrum is complete!", new Object[0]).func_150258_a("\n").func_150257_a((ITextComponent)Lang.chat("Sending %s RF energy per tick", StringHelper.format(25000000))));
        }
        else {
            final BlockMachine blockMachine = XU2Entries.machineEntry.value;
            ITextComponent textComponent = null;
            if (!missingGenerators.isEmpty()) {
                textComponent = Lang.chat("%s generators are missing:", missingGenerators.size()).func_150258_a("\n");
                for (int i = 0; i < missingGenerators.size(); ++i) {
                    final Machine missingGenerator = missingGenerators.get(i);
                    if (i > 0) {
                        textComponent = textComponent.func_150258_a("\n-");
                    }
                    textComponent = textComponent.func_150258_a("-").func_150257_a(blockMachine.createStack(missingGenerator).func_151000_E());
                }
            }
            if (!unPoweredGenerators.isEmpty()) {
                final ITextComponent t = Lang.chat("%s generators are not running:", unPoweredGenerators.size()).func_150258_a("\n");
                if (textComponent == null) {
                    textComponent = t;
                }
                else {
                    textComponent = textComponent.func_150258_a("\n").func_150257_a(t);
                }
                for (int j = 0; j < unPoweredGenerators.size(); ++j) {
                    final Machine unPoweredGenerator = unPoweredGenerators.get(j);
                    if (j > 0) {
                        textComponent = textComponent.func_150258_a("\n");
                    }
                    textComponent = textComponent.func_150258_a("-").func_150257_a(blockMachine.createStack(unPoweredGenerator).func_151000_E());
                    if (n > 1) {
                        textComponent = textComponent.func_150258_a(" (x").func_150258_a(Integer.toString(numMissingGenerators.get((Object)unPoweredGenerator))).func_150258_a(")");
                    }
                }
            }
            SpecialChat.sendChat(playerIn, textComponent);
        }
        return true;
    }
    
    public float getPower() {
        return Float.NaN;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.extractBuffer = 0;
        Label_0553: {
            if (!this.active) {
                if (this.providing) {
                    this.markForUpdate();
                }
                this.providing = false;
            }
            else {
                final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreqRaw(this.frequency);
                final Collection<IPower> s;
                if (freq == null || (s = freq.getSubTypes(TileRainbowGenerator.rainbowGenerators)) == null) {
                    if (this.providing) {
                        this.markForUpdate();
                    }
                    this.providing = false;
                    return;
                }
                int n = 1;
                for (final IPower iPower : s) {
                    if (iPower == this) {
                        break;
                    }
                    ++n;
                }
                for (final Machine generator : TileRainbowGenerator.GENERATORS) {
                    final Collection<IPower> subTypes = freq.getSubTypes(generator.location);
                    if (subTypes == null || subTypes.size() < n) {
                        if (this.providing) {
                            this.markForUpdate();
                        }
                        this.providing = false;
                        return;
                    }
                }
                final Machine[] generators2 = TileRainbowGenerator.GENERATORS;
                final int length2 = generators2.length;
                int l = 0;
            Label_0223:
                while (l < length2) {
                    final Machine generator = generators2[l];
                    final Collection<TileMachine> subTypes2 = freq.getSubTypes(generator.location);
                    int k = 0;
                    if (subTypes2 != null) {
                        for (final TileMachine subType : subTypes2) {
                            if (subType.isProcessing() && ++k >= n) {
                                ++l;
                                continue Label_0223;
                            }
                        }
                    }
                    if (this.providing) {
                        this.markForUpdate();
                    }
                    this.providing = false;
                    return;
                }
                if (!this.providing) {
                    this.markForUpdate();
                }
                this.providing = true;
                this.extractBuffer = 25000000;
                for (int pass = 0; pass < 2; ++pass) {
                    for (final EnumFacing facing : FacingHelper.randOrders[this.field_145850_b.field_73012_v.nextInt(12)]) {
                        final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
                        if (tileEntity != null) {
                            final IEnergyStorage storage = CapGetter.energyReceiver.getInterface((ICapabilityProvider)tileEntity, facing.func_176734_d());
                            if (storage != null && storage.canReceive()) {
                                if (pass == 0) {
                                    final int i = storage.receiveEnergy(this.extractBuffer, true);
                                    this.extractBuffer -= storage.receiveEnergy(i >> 2 | 0x1, false);
                                }
                                else {
                                    this.extractBuffer -= storage.receiveEnergy(this.extractBuffer, false);
                                }
                                if (this.extractBuffer <= 0) {
                                    this.extractBuffer = 0;
                                    break Label_0553;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Nullable
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return this.INFINISTORAGE;
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeBoolean(this.providing);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.providing = packet.readBoolean();
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return pass == 1 && this.providing;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return TileRainbowGenerator.INFINITE_EXTENT_AABB;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isGlobalRenderer() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void render(final IBlockAccess world, final BlockPos pos, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer) {
        if (this.providing) {
            final Vector3f[] vecs = { new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f) };
            final Random rand = new Random(425L + pos.hashCode());
            final Matrix4f matrix = new Matrix4f();
            matrix.setIdentity();
            final Vector4f b = new Vector4f();
            final Vector4f c = new Vector4f();
            final Vector4f d = new Vector4f();
            for (int i = 0; i < 32; ++i) {
                for (final Vector3f vec : vecs) {
                    QuadHelper.rotate(6.2831855f * rand.nextFloat() + MCTimer.renderTimer / 360.0f, vec, matrix, matrix);
                }
                final float r = (1.0f + rand.nextFloat() * 2.5f) * 5.0f;
                QuadHelper.rotate(MCTimer.renderTimer / 180.0f, new Vector3f(0.0f, 1.0f, 0.0f), matrix, matrix);
                b.set(0.0f, 0.126f * r, 0.5f * r, 1.0f);
                c.set(0.0f, -0.126f * r, 0.5f * r, 1.0f);
                d.set(0.0f, 0.0f, 0.6f * r, 1.0f);
                matrix.transform((Tuple4f)b);
                matrix.transform((Tuple4f)c);
                matrix.transform((Tuple4f)d);
                final int rgb = Color.HSBtoRGB(i / 16.0f, 1.0f, 1.0f);
                final float col_r = ColorHelper.getRF(rgb);
                final float col_g = ColorHelper.getGF(rgb);
                final float col_b = ColorHelper.getBF(rgb);
                renderer.pos(pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f).color(col_r, col_g, col_b, 0.9f).endVertex();
                renderer.pos(pos.func_177958_n() + 0.5f + b.x, pos.func_177956_o() + 0.5f + b.y, pos.func_177952_p() + 0.5f + b.z).color(col_r, col_g, col_b, 0.01f).endVertex();
                renderer.pos(pos.func_177958_n() + 0.5f + d.x, pos.func_177956_o() + 0.5f + d.y, pos.func_177952_p() + 0.5f + d.z).color(col_r, col_g, col_b, 0.01f).endVertex();
                renderer.pos(pos.func_177958_n() + 0.5f + c.x, pos.func_177956_o() + 0.5f + c.y, pos.func_177952_p() + 0.5f + c.z).color(col_r, col_g, col_b, 0.01f).endVertex();
            }
        }
    }
    
    public void preRender(final int destroyStage) {
        RenderHelper.func_74518_a();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179129_p();
        GlStateManager.func_179090_x();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179132_a(false);
    }
    
    public void postRender(final int destroyStage) {
        GlStateManager.func_179098_w();
        RenderHelper.func_74519_b();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179141_d();
        RenderHelper.func_74519_b();
    }
    
    @SideOnly(Side.CLIENT)
    public int getDrawMode() {
        return 7;
    }
    
    @SideOnly(Side.CLIENT)
    public VertexFormat getVertexFormat() {
        return DefaultVertexFormats.field_181706_f;
    }
    
    public Collection<ResourceLocation> getTypes() {
        return TileRainbowGenerator.rainbowGeneratorsCollection;
    }
    
    static {
        GENERATORS = new Machine[] { XUMachineGenerators.CULINARY_GENERATOR, XUMachineGenerators.DEATH_GENERATOR, XUMachineGenerators.DRAGON_GENERATOR, XUMachineGenerators.ENCHANT_GENERATOR, XUMachineGenerators.ENDER_GENERATOR, XUMachineGenerators.FURNACE_GENERATOR, XUMachineGenerators.ICE_GENERATOR, XUMachineGenerators.LAVA_GENERATOR, XUMachineGenerators.NETHERSTAR_GENERATOR, XUMachineGenerators.OVERCLOCK_GENERATOR, XUMachineGenerators.PINK_GENERATOR, XUMachineGenerators.POTION_GENERATOR, XUMachineGenerators.REDSTONE_GENERATOR, XUMachineGenerators.SLIME_GENERATOR, XUMachineGenerators.SURVIVALIST_GENERATOR, XUMachineGenerators.TNT_GENERATOR };
        rainbowGenerators = new ResourceLocation("extrautils2", "rainbowGenerators");
        rainbowGeneratorsCollection = (Collection)ImmutableList.of((Object)TileRainbowGenerator.rainbowGenerators);
        MinecraftForge.EVENT_BUS.register((Object)TileRainbowGenerator.class);
    }
}
