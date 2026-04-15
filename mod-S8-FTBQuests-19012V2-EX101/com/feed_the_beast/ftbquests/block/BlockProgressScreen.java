// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenPart;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumHand;
import com.feed_the_beast.ftbquests.tile.IProgressScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenCore;

public class BlockProgressScreen extends BlockWithHorizontalFacing
{
    private static TileProgressScreenCore staticTile;
    
    public static TileProgressScreenCore getStatic() {
        if (BlockProgressScreen.staticTile == null) {
            BlockProgressScreen.staticTile = new TileProgressScreenCore();
        }
        return BlockProgressScreen.staticTile;
    }
    
    public BlockProgressScreen() {
        super(Material.field_151573_f, MapColor.field_151646_E);
        this.func_149711_c(0.3f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockProgressScreen.field_185512_D, (Comparable)EnumFacing.NORTH));
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileProgressScreenCore();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        items.add((Object)new ItemStack((Block)this));
        final TileProgressScreenCore t = getStatic();
        for (int i = 1; i <= 4; ++i) {
            t.resetData();
            t.width = i;
            t.height = i * 2;
            final ItemStack stack = new ItemStack((Block)this);
            t.writeToItem(stack);
            items.add((Object)stack);
        }
        t.resetData();
        t.width = 2;
        t.height = 3;
        final ItemStack stack2 = new ItemStack((Block)this);
        t.writeToItem(stack2);
        items.add((Object)stack2);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return FTBQuestsItems.SCREEN;
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = new ItemStack(FTBQuestsItems.PROGRESS_SCREEN);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IProgressScreen) {
            final TileProgressScreenCore screen = ((IProgressScreen)tileEntity).getScreen();
            if (screen != null) {
                screen.writeToPickBlock(stack);
            }
        }
        return stack;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (facing != state.func_177229_b((IProperty)BlockProgressScreen.field_185512_D)) {
            return false;
        }
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IProgressScreen) {
            final IProgressScreen base = (IProgressScreen)tileEntity;
            final TileProgressScreenCore screen = base.getScreen();
            if (screen != null) {
                if (player.func_70093_af()) {
                    if (player instanceof EntityPlayerMP) {
                        screen.onClicked((EntityPlayerMP)player, 0.0, 0.0);
                    }
                    return true;
                }
                if (facing == state.func_177229_b((IProperty)BlockProgressScreen.field_185512_D)) {
                    if (player instanceof EntityPlayerMP) {
                        screen.onClicked((EntityPlayerMP)player, BlockTaskScreen.getClickX(facing, base.getOffsetX(), base.getOffsetZ(), hitX, hitZ, screen.width), BlockTaskScreen.getClickY(base.getOffsetY(), hitY, screen.height));
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileProgressScreenCore) {
            final TileProgressScreenCore screen = (TileProgressScreenCore)tileEntity;
            screen.readFromItem(stack);
            screen.setIDFromPlacer(placer);
            if (!world.field_72995_K && !ServerQuestFile.INSTANCE.chapters.isEmpty()) {
                screen.chapter = ServerQuestFile.INSTANCE.chapters.get(0).id;
            }
            screen.facing = (EnumFacing)state.func_177229_b((IProperty)BlockProgressScreen.field_185512_D);
            if (screen.width > 0 || screen.height > 0) {
                final IBlockState state2 = FTBQuestsBlocks.PROGRESS_SCREEN_PART.func_176223_P().func_177226_a((IProperty)BlockProgressScreen.field_185512_D, (Comparable)screen.getFacing());
                final boolean xaxis = screen.facing.func_176740_k() == EnumFacing.Axis.X;
                for (int y = 0; y < screen.height + 1; ++y) {
                    for (int x = -screen.width; x <= screen.width; ++x) {
                        if (x != 0 || y != 0) {
                            final int offX = xaxis ? 0 : x;
                            final int offZ = xaxis ? x : 0;
                            world.func_175698_g(new BlockPos(pos.func_177958_n() + offX, pos.func_177956_o() + y, pos.func_177952_p() + offZ));
                        }
                    }
                }
                for (int y = 0; y < screen.height + 1; ++y) {
                    for (int x = -screen.width; x <= screen.width; ++x) {
                        if (x != 0 || y != 0) {
                            final int offX = xaxis ? 0 : x;
                            final int offZ = xaxis ? x : 0;
                            final BlockPos pos2 = new BlockPos(pos.func_177958_n() + offX, pos.func_177956_o() + y, pos.func_177952_p() + offZ);
                            world.func_175656_a(pos2, state2);
                            final TileEntity tileEntity2 = world.func_175625_s(pos2);
                            if (tileEntity2 instanceof TileProgressScreenPart) {
                                ((TileProgressScreenPart)tileEntity2).setOffset(offX, y, offZ);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Nullable
    public String getHarvestTool(final IBlockState state) {
        return null;
    }
    
    public int getHarvestLevel(final IBlockState state) {
        return -1;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileProgressScreenCore) {
            final TileProgressScreenCore screen = (TileProgressScreenCore)tileEntity;
            if (screen.width > 0 || screen.height > 0) {
                BlockTaskScreen.BREAKING_SCREEN = true;
                final boolean xaxis = ((EnumFacing)state.func_177229_b((IProperty)BlockProgressScreen.field_185512_D)).func_176740_k() == EnumFacing.Axis.X;
                for (int y = 0; y < screen.height + 1; ++y) {
                    for (int x = -screen.width; x <= screen.width; ++x) {
                        if (x != 0 || y != 0) {
                            final int offX = xaxis ? 0 : x;
                            final int offZ = xaxis ? x : 0;
                            final BlockPos pos2 = new BlockPos(pos.func_177958_n() + offX, pos.func_177956_o() + y, pos.func_177952_p() + offZ);
                            final IBlockState state2 = world.func_180495_p(pos2);
                            if (state2.func_177230_c() == FTBQuestsBlocks.PROGRESS_SCREEN_PART) {
                                world.func_175698_g(pos2);
                            }
                        }
                    }
                }
                BlockTaskScreen.BREAKING_SCREEN = false;
            }
        }
        super.func_180663_b(world, pos, state);
    }
    
    @Deprecated
    public AxisAlignedBB func_180640_a(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IProgressScreen) {
            final TileProgressScreenCore screen = ((IProgressScreen)tileEntity).getScreen();
            if (screen != null) {
                return getScreenAABB(screen.func_174877_v(), screen.getFacing(), screen.width, screen.height);
            }
        }
        return new AxisAlignedBB(0.0, -1.0, 0.0, 0.0, -1.0, 0.0);
    }
    
    public static AxisAlignedBB getScreenAABB(final BlockPos pos, final EnumFacing facing, final int w, final int h) {
        if (w == 0 && h == 0) {
            return BlockProgressScreen.field_185505_j.func_186670_a(pos);
        }
        final boolean xaxis = facing.func_176740_k() == EnumFacing.Axis.X;
        if (xaxis) {
            return new AxisAlignedBB((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)(pos.func_177952_p() - w), pos.func_177958_n() + 1.0, pos.func_177956_o() + h + 1.0, pos.func_177952_p() + w + 1.0);
        }
        return new AxisAlignedBB((double)(pos.func_177958_n() - w), (double)pos.func_177956_o(), (double)pos.func_177952_p(), pos.func_177958_n() + w + 1.0, pos.func_177956_o() + h + 1.0, pos.func_177952_p() + 1.0);
    }
    
    @Deprecated
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IProgressScreen) {
            final TileProgressScreenCore core = ((IProgressScreen)tileEntity).getScreen();
            if (core != null && core.indestructible) {
                return -1.0f;
            }
        }
        return super.func_176195_g(state, world, pos);
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, @Nullable final Entity exploder, final Explosion explosion) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IProgressScreen) {
            final TileProgressScreenCore core = ((IProgressScreen)tileEntity).getScreen();
            if (core != null && core.indestructible) {
                return Float.MAX_VALUE;
            }
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    @Deprecated
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof IProgressScreen) {
            final TileProgressScreenCore core = ((IProgressScreen)tileEntity).getScreen();
            if (core != null && core.skin != BlockUtils.AIR_STATE) {
                return core.skin;
            }
        }
        return state;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final TileProgressScreenCore t = getStatic();
        t.resetData();
        t.readFromItem(stack);
        tooltip.add(I18n.func_135052_a("tile.ftbquests.screen.size", new Object[0]) + ": " + TextFormatting.GOLD + (1 + t.width * 2) + " x " + (1 + t.height));
        if (!ClientQuestFile.exists()) {
            return;
        }
        final Chapter chapter = ClientQuestFile.INSTANCE.getChapter(t.chapter);
        if (chapter == null) {
            return;
        }
        tooltip.add(chapter.getYellowDisplayName());
        if (!t.team.isEmpty()) {
            final QuestData data = ClientQuestFile.INSTANCE.getData(t.team);
            if (data != null) {
                tooltip.add(I18n.func_135052_a("ftbquests.progress", new Object[0]) + ": " + TextFormatting.BLUE + chapter.getRelativeProgress(data) + "%");
            }
        }
    }
}
