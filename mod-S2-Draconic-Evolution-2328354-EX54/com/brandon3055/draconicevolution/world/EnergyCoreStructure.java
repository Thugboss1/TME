// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.world;

import com.brandon3055.draconicevolution.DEConfig;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import com.brandon3055.brandonscore.utils.ModelUtils;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.draconicevolution.client.gui.GuiEnergyCore;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.IMultiBlockPart;
import com.brandon3055.draconicevolution.blocks.tileentity.TileInvisECoreBlock;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.util.math.Vec3i;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import com.brandon3055.brandonscore.lib.MultiBlockStorage;
import com.brandon3055.brandonscore.utils.MultiBlockHelper;

public class EnergyCoreStructure extends MultiBlockHelper
{
    private final int FLAG_RENDER = 0;
    private final int FLAG_FORME = 1;
    private final int FLAG_REVERT = 2;
    private MultiBlockStorage[] structureTiers;
    private TileEnergyStorageCore core;
    public static boolean coreForming;
    
    public EnergyCoreStructure() {
        this.structureTiers = new MultiBlockStorage[8];
    }
    
    public EnergyCoreStructure initialize(final TileEnergyStorageCore core) {
        this.core = core;
        this.structureTiers[0] = this.buildTier1();
        this.structureTiers[1] = this.buildTier2();
        this.structureTiers[2] = this.buildTier3();
        this.structureTiers[3] = this.buildTier4();
        this.structureTiers[4] = this.buildTier5();
        this.structureTiers[5] = this.buildTier6();
        this.structureTiers[6] = this.buildTier7();
        this.structureTiers[7] = this.buildTierOMG();
        return this;
    }
    
    public boolean checkTier(final int tier) {
        final BlockPos offset = this.getCoreOffset(tier);
        switch (tier) {
            case 1: {
                return this.structureTiers[0].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 2: {
                return this.structureTiers[1].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 3: {
                return this.structureTiers[2].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 4: {
                return this.structureTiers[3].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 5: {
                return this.structureTiers[4].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 6: {
                return this.structureTiers[5].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 7: {
                return this.structureTiers[6].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            case 8: {
                return this.structureTiers[7].checkStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
            }
            default: {
                if (tier <= 0) {
                    LogHelper.error((Object)"[EnergyCoreStructure] Tier value to small. As far as TileEnergyStorageCore is concerned the tiers now start at 1 not 0. This class automatically handles the conversion now");
                }
                else {
                    LogHelper.error((Object)"[EnergyCoreStructure#checkTeir] What exactly were you expecting after Tier 8? Infinity.MAX_VALUE?");
                }
                return false;
            }
        }
    }
    
    public void placeTier(final int tier) {
        final BlockPos offset = this.getCoreOffset(tier);
        switch (tier) {
            case 1: {
                this.structureTiers[0].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 2: {
                this.structureTiers[1].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 3: {
                this.structureTiers[2].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 4: {
                this.structureTiers[3].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 5: {
                this.structureTiers[4].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 6: {
                this.structureTiers[5].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 7: {
                this.structureTiers[6].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            case 8: {
                this.structureTiers[7].placeStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)offset));
                return;
            }
            default: {
                if (tier <= 0) {
                    LogHelper.error((Object)"[EnergyCoreStructure] Tier value to small. As far as TileEnergyStorageCore is concerned the tiers now start at 1 not 0. This class automatically handles the conversion now");
                }
                else {
                    LogHelper.error((Object)"[EnergyCoreStructure#placeTier] What exactly were you expecting after Tier 8? Infinity.MAX_VALUE?");
                }
            }
        }
    }
    
    public void renderTier(final int tier) {
        this.forTier(tier, 0);
    }
    
    public void formTier(final int tier) {
        EnergyCoreStructure.coreForming = true;
        this.forTier(tier, 1);
        EnergyCoreStructure.coreForming = false;
    }
    
    public void revertTier(final int tier) {
        this.forTier(tier, 2);
    }
    
    private void forTier(int tier, final int flag) {
        if (--tier < 0) {
            LogHelper.error((Object)"[EnergyCoreStructure] Tier value to small. As far as TileEnergyStorageCore is concerned the tiers now start at 1 not 0. This class automatically handles the conversion now");
        }
        else if (tier >= this.structureTiers.length) {
            LogHelper.error((Object)"[EnergyCoreStructure#placeTier] What exactly were you expecting after Tier 8? Infinity.MAX_VALUE?");
        }
        else {
            this.structureTiers[tier].forEachInStructure(this.core.func_145831_w(), this.core.func_174877_v().func_177971_a((Vec3i)this.getCoreOffset(tier + 1)), flag);
        }
    }
    
    public MultiBlockStorage getStorageForTier(final int tier) {
        return this.structureTiers[tier - 1];
    }
    
    public void forBlock(final String name, final World world, final BlockPos pos, final BlockPos startPos, final int flag) {
        if (name.isEmpty() || name.equals("draconicevolution:energy_storage_core")) {
            return;
        }
        if (flag == 0) {
            if (world.field_72995_K) {
                this.renderBuildGuide(name, world, pos, startPos, flag);
            }
        }
        else if (flag == 1) {
            world.func_175656_a(pos, DEFeatures.invisECoreBlock.func_176223_P());
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileInvisECoreBlock) {
                ((TileInvisECoreBlock)tile).blockName = name;
                ((TileInvisECoreBlock)tile).setController(this.core);
            }
        }
        else if (flag == 2) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileInvisECoreBlock) {
                ((TileInvisECoreBlock)tile).revert();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    private void renderBuildGuide(final String name, final World world, final BlockPos pos, final BlockPos startPos, final int flag) {
        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(name));
        final Vec3D corePos = Vec3D.getCenter(startPos.func_177973_b((Vec3i)this.getCoreOffset(this.core.tier.value)));
        final double dist = Utils.getDistanceAtoB(corePos, Vec3D.getCenter(pos));
        double pDist = Minecraft.func_71410_x().field_71439_g.func_70011_f(corePos.x, corePos.y, corePos.z);
        if (GuiEnergyCore.layer != -1) {
            pDist = GuiEnergyCore.layer + 2;
        }
        final IBlockState atPos = world.func_180495_p(pos);
        final boolean invalid = !world.func_175623_d(pos) && (atPos.func_177230_c().getRegistryName() == null || !atPos.func_177230_c().getRegistryName().toString().equals(name));
        if (dist + 2.0 > pDist && !invalid) {
            return;
        }
        if (name.equals("") || name.equals("air")) {
            return;
        }
        BlockPos translation = new BlockPos(pos.func_177958_n() - startPos.func_177958_n(), pos.func_177956_o() - startPos.func_177956_o(), pos.func_177952_p() - startPos.func_177952_p());
        translation = translation.func_177971_a((Vec3i)this.getCoreOffset(this.core.tier.value));
        int alpha = -16777216;
        if (invalid) {
            alpha = (int)((Math.sin(ClientEventHandler.elapsedTicks / 20.0) + 1.0) / 2.0 * 255.0) << 24;
        }
        final IBlockState state = block.func_176223_P();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)translation.func_177958_n(), (float)translation.func_177956_o(), (float)translation.func_177952_p());
        if (invalid) {
            GlStateManager.func_179097_i();
            GlStateManager.func_179092_a(516, 0.0f);
            final double s = Math.sin(ClientEventHandler.elapsedTicks / 10.0) * 0.1;
            GlStateManager.func_179139_a(0.8 + s, 0.8 + s, 0.8 + s);
            GlStateManager.func_179137_b(0.1 - s, 0.1 - s, 0.1 - s);
        }
        else {
            GlStateManager.func_179139_a(0.8, 0.8, 0.8);
            GlStateManager.func_179137_b(0.1, 0.1, 0.1);
        }
        final float brightnessX = OpenGlHelper.lastBrightnessX;
        final float brightnessY = OpenGlHelper.lastBrightnessY;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 150.0f, 150.0f);
        final List<BakedQuad> blockQuads = ModelUtils.getModelQuads(state);
        ModelUtils.renderQuadsARGB((List)blockQuads, (invalid ? 5242880 : 4210752) | alpha);
        if (invalid) {
            GlStateManager.func_179126_j();
            GlStateManager.func_179092_a(516, 0.1f);
        }
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, brightnessX, brightnessY);
        GlStateManager.func_179121_F();
    }
    
    private MultiBlockStorage buildTier1() {
        final MultiBlockStorage storage = new MultiBlockStorage(1, (MultiBlockHelper)this);
        final String X = "draconicevolution:energy_storage_core";
        storage.addRow(new String[] { X });
        return storage;
    }
    
    private MultiBlockStorage buildTier2() {
        final MultiBlockStorage storage = new MultiBlockStorage(3, (MultiBlockHelper)this);
        final String e = "";
        final String X = "draconicevolution:energy_storage_core";
        final String D = "draconicevolution:draconium_block";
        storage.addRow(new String[] { e, e, e });
        storage.addRow(new String[] { e, D, e });
        storage.addRow(new String[] { e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, D, e });
        storage.addRow(new String[] { D, X, D });
        storage.addRow(new String[] { e, D, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e });
        storage.addRow(new String[] { e, D, e });
        storage.addRow(new String[] { e, e, e });
        return storage;
    }
    
    private MultiBlockStorage buildTier3() {
        final MultiBlockStorage storage = new MultiBlockStorage(3, (MultiBlockHelper)this);
        final String X = "draconicevolution:energy_storage_core";
        final String D = "draconicevolution:draconium_block";
        storage.addRow(new String[] { D, D, D });
        storage.addRow(new String[] { D, D, D });
        storage.addRow(new String[] { D, D, D });
        storage.newLayer();
        storage.addRow(new String[] { D, D, D });
        storage.addRow(new String[] { D, X, D });
        storage.addRow(new String[] { D, D, D });
        storage.newLayer();
        storage.addRow(new String[] { D, D, D });
        storage.addRow(new String[] { D, D, D });
        storage.addRow(new String[] { D, D, D });
        return storage;
    }
    
    private MultiBlockStorage buildTier4() {
        final MultiBlockStorage storage = new MultiBlockStorage(5, (MultiBlockHelper)this);
        final String e = "";
        final String X = "draconicevolution:energy_storage_core";
        final String D = "draconicevolution:draconium_block";
        final String R = "minecraft:redstone_block";
        storage.addRow(new String[] { e, e, e, e, e });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.newLayer();
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { D, R, X, R, D });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.newLayer();
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, D });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { e, D, D, D, e });
        storage.addRow(new String[] { e, e, e, e, e });
        return storage;
    }
    
    private MultiBlockStorage buildTier5() {
        final MultiBlockStorage storage = new MultiBlockStorage(7, (MultiBlockHelper)this);
        final String e = "";
        final String X = "draconicevolution:energy_storage_core";
        final String D = "draconicevolution:draconium_block";
        final String R = "minecraft:redstone_block";
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, X, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e });
        return storage;
    }
    
    private MultiBlockStorage buildTier6() {
        final MultiBlockStorage storage = new MultiBlockStorage(9, (MultiBlockHelper)this);
        final String e = "";
        final String X = "draconicevolution:energy_storage_core";
        final String D = "draconicevolution:draconium_block";
        final String R = "minecraft:redstone_block";
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, X, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, D, D, D, D, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e });
        return storage;
    }
    
    private MultiBlockStorage buildTier7() {
        final MultiBlockStorage storage = new MultiBlockStorage(11, (MultiBlockHelper)this);
        final String e = "";
        final String X = "draconicevolution:energy_storage_core";
        final String D = "draconicevolution:draconium_block";
        final String R = "minecraft:redstone_block";
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, X, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { D, R, R, R, R, R, R, R, R, R, D });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, D, R, R, R, R, R, R, R, D, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, D, R, R, R, R, R, D, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, R, R, R, D, e, e, e });
        storage.addRow(new String[] { e, e, e, D, D, D, D, D, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.newLayer();
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, D, D, D, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e });
        return storage;
    }
    
    private MultiBlockStorage buildTierOMG() {
        final MultiBlockStorage storage = new MultiBlockStorage(13, (MultiBlockHelper)this);
        final String e = "";
        final String X = "draconicevolution:energy_storage_core";
        final String A = "draconicevolution:draconic_block";
        final String D = "draconicevolution:draconium_block";
        if (DEConfig.hardMode) {
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, X, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { A, A, D, D, D, D, D, D, D, D, D, A, A });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, A, A, D, D, D, D, D, D, D, A, A, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, D, D, D, D, D, A, A, e, e });
            storage.addRow(new String[] { e, e, A, A, A, A, A, A, A, A, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
        }
        else {
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, X, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { A, D, D, D, D, D, D, D, D, D, D, D, A });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, A, D, D, D, D, D, D, D, D, D, A, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, A, D, D, D, D, D, D, D, A, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, D, D, D, D, D, A, e, e, e });
            storage.addRow(new String[] { e, e, e, A, A, A, A, A, A, A, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.newLayer();
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, A, A, A, A, A, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
            storage.addRow(new String[] { e, e, e, e, e, e, e, e, e, e, e, e, e });
        }
        return storage;
    }
    
    public boolean checkBlock(final String name, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        return (tile instanceof TileInvisECoreBlock && ((TileInvisECoreBlock)tile).blockName.equals(name)) || super.checkBlock(name, world, pos);
    }
    
    public BlockPos getCoreOffset(final int tier) {
        final int offset = (tier == 1) ? 0 : ((tier == 2 || tier == 3) ? -1 : (-(tier - 2)));
        return new BlockPos(offset, offset, offset);
    }
    
    public void setBlock(final String name, final World world, final BlockPos pos) {
        if (!name.equals("draconicevolution:energy_storage_core") && name.length() > 0) {
            super.setBlock(name, world, pos);
        }
    }
    
    static {
        EnergyCoreStructure.coreForming = false;
    }
}
