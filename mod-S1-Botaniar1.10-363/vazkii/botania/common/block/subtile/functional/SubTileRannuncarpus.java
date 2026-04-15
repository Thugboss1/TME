// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IFloatingFlower;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.api.subtile.ISubTileContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemPiston;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.api.item.IFlowerPlaceable;
import net.minecraft.item.ItemRedstone;
import net.minecraft.item.ItemBlockSpecial;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileRannuncarpus extends SubTileFunctional
{
    private static final int RANGE = 2;
    private static final int RANGE_Y = 3;
    private static final int RANGE_PLACE_MANA = 8;
    private static final int RANGE_PLACE = 6;
    private static final int RANGE_PLACE_Y = 6;
    private static final int RANGE_PLACE_MANA_MINI = 3;
    private static final int RANGE_PLACE_MINI = 2;
    private static final int RANGE_PLACE_Y_MINI = 2;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K || this.redstoneSignal > 0) {
            return;
        }
        if (this.ticksExisted % 10 == 0) {
            final IBlockState filter = this.getUnderlyingBlock();
            boolean scanned = false;
            final List<BlockPos> validPositions = new ArrayList<BlockPos>();
            final int rangePlace = this.getRange();
            final int rangePlaceY = this.getRangeY();
            final BlockPos pos = this.supertile.func_174877_v();
            final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.supertile.func_174877_v().func_177982_a(-2, -3, -2), this.supertile.func_174877_v().func_177982_a(3, 4, 3)));
            final int slowdown = this.getSlowdownFactor();
            for (final EntityItem item : items) {
                if (item.field_70292_b >= 60 + slowdown && !item.field_70128_L) {
                    if (item.func_92059_d().func_190926_b()) {
                        continue;
                    }
                    final ItemStack stack = item.func_92059_d();
                    final Item stackItem = stack.func_77973_b();
                    if (!(stackItem instanceof ItemBlock) && !(stackItem instanceof ItemBlockSpecial) && !(stackItem instanceof ItemRedstone) && !(stackItem instanceof IFlowerPlaceable)) {
                        continue;
                    }
                    if (!scanned) {
                        for (final BlockPos pos_ : BlockPos.func_177980_a(pos.func_177982_a(-rangePlace, -rangePlaceY, -rangePlace), pos.func_177982_a(rangePlace, rangePlaceY, rangePlace))) {
                            final IBlockState stateAbove = this.supertile.func_145831_w().func_180495_p(pos_.func_177984_a());
                            final Block blockAbove = stateAbove.func_177230_c();
                            final BlockPos up = pos_.func_177984_a();
                            if (filter == this.supertile.func_145831_w().func_180495_p(pos_) && (blockAbove.isAir(stateAbove, (IBlockAccess)this.supertile.func_145831_w(), up) || blockAbove.func_176200_f((IBlockAccess)this.supertile.func_145831_w(), up))) {
                                validPositions.add(up);
                            }
                        }
                        scanned = true;
                    }
                    if (validPositions.isEmpty()) {
                        continue;
                    }
                    final BlockPos coords = validPositions.get(this.supertile.func_145831_w().field_73012_v.nextInt(validPositions.size()));
                    IBlockState stateToPlace = null;
                    if (stackItem instanceof IFlowerPlaceable) {
                        stateToPlace = ((IFlowerPlaceable)stackItem).getBlockToPlaceByFlower(stack, this, coords);
                    }
                    if (stackItem instanceof ItemBlock) {
                        int blockMeta = stackItem.func_77647_b(stack.func_77952_i());
                        if (stackItem instanceof ItemPiston) {
                            blockMeta = 0;
                        }
                        stateToPlace = ((ItemBlock)stackItem).func_179223_d().func_176203_a(blockMeta);
                    }
                    else if (stackItem instanceof ItemBlockSpecial) {
                        stateToPlace = ((ItemBlockSpecial)stackItem).getBlock().func_176223_P();
                    }
                    else if (stackItem instanceof ItemRedstone) {
                        stateToPlace = Blocks.field_150488_af.func_176223_P();
                    }
                    if (stateToPlace != null && stateToPlace.func_177230_c().func_176196_c(this.supertile.func_145831_w(), coords)) {
                        this.supertile.func_145831_w().func_180501_a(coords, stateToPlace, 3);
                        if (ConfigHandler.blockBreakParticles) {
                            this.supertile.func_145831_w().func_175718_b(2001, coords, Block.func_176210_f(stateToPlace));
                        }
                        validPositions.remove(coords);
                        ItemBlock.func_179224_a(this.supertile.func_145831_w(), (EntityPlayer)null, coords, stack);
                        final TileEntity tile = this.supertile.func_145831_w().func_175625_s(coords);
                        if (tile != null && tile instanceof ISubTileContainer) {
                            final ISubTileContainer container = (ISubTileContainer)tile;
                            final String subtileName = ItemBlockSpecialFlower.getType(stack);
                            container.setSubTile(subtileName);
                            final SubTileEntity subtile = container.getSubTile();
                            subtile.onBlockPlacedBy(this.supertile.func_145831_w(), coords, this.supertile.func_145831_w().func_180495_p(coords), null, stack);
                        }
                        if (stackItem instanceof IFlowerPlaceable) {
                            ((IFlowerPlaceable)stackItem).onBlockPlacedByFlower(stack, this, coords);
                        }
                        stack.func_190918_g(1);
                        if (this.mana > 1) {
                            --this.mana;
                        }
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    public IBlockState getUnderlyingBlock() {
        return this.supertile.func_145831_w().func_180495_p(this.supertile.func_174877_v().func_177979_c((this.supertile instanceof IFloatingFlower) ? 1 : 2));
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        super.renderHUD(mc, res);
        final IBlockState filter = this.getUnderlyingBlock();
        final ItemStack recieverStack = new ItemStack(Item.func_150898_a(filter.func_177230_c()), 1, filter.func_177230_c().func_176201_c(filter));
        final int color = this.getColor();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (!recieverStack.func_190926_b()) {
            final String stackName = recieverStack.func_82833_r();
            final int width = 16 + mc.field_71466_p.func_78256_a(stackName) / 2;
            final int x = res.func_78326_a() / 2 - width;
            final int y = res.func_78328_b() / 2 + 30;
            mc.field_71466_p.func_175063_a(stackName, (float)(x + 20), (float)(y + 5), color);
            RenderHelper.func_74520_c();
            mc.func_175599_af().func_180450_b(recieverStack, x, y);
            RenderHelper.func_74518_a();
        }
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), this.getRange());
    }
    
    public int getRange() {
        return (this.mana > 0) ? 8 : 6;
    }
    
    public int getRangeY() {
        return 6;
    }
    
    @Override
    public int getMaxMana() {
        return 20;
    }
    
    @Override
    public int getColor() {
        return 16757375;
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.rannuncarpus;
    }
    
    public static class Mini extends SubTileRannuncarpus
    {
        @Override
        public int getRange() {
            return (this.mana > 0) ? 3 : 2;
        }
        
        @Override
        public int getRangeY() {
            return 2;
        }
    }
}
