// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import net.minecraft.util.IStringSerializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import java.awt.Color;
import javax.annotation.Nullable;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Map;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.tiles.TileCandle;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import forestry.api.core.Tabs;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.item.Item;
import java.util.Set;
import com.google.common.collect.ImmutableMap;
import forestry.core.blocks.IColoredBlock;
import net.minecraft.block.ITileEntityProvider;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockTorch;

public class BlockCandle extends BlockTorch implements IItemModelRegister, ITileEntityProvider, IColoredBlock
{
    private static final ImmutableMap<String, Integer> colours;
    public static final Set<Item> lightingItems;
    public static final String colourTagName = "colour";
    public static final PropertyEnum<State> STATE;
    private final ThreadLocal<ItemStack> drop;
    
    public BlockCandle() {
        this.drop = new ThreadLocal<ItemStack>();
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149647_a(Tabs.tabApiculture);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCandle.field_176596_a, (Comparable)EnumFacing.UP).func_177226_a((IProperty)BlockCandle.STATE, (Comparable)State.OFF));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCandle.field_176596_a, (IProperty)BlockCandle.STATE });
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileCandle tileCandle = TileUtil.getTile(world, pos, TileCandle.class);
        if (tileCandle != null && tileCandle.isLit()) {
            state = state.func_177226_a((IProperty)BlockCandle.STATE, (Comparable)State.ON);
        }
        return super.func_176221_a(state, world, pos);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileCandle();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "candle");
        manager.registerItemModel(item, 1, "candle");
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileCandle candle = TileUtil.getTile(world, pos, TileCandle.class);
        if (candle != null && candle.isLit()) {
            return 14;
        }
        return 0;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileCandle tileCandle = TileUtil.getTile((IBlockAccess)worldIn, pos, TileCandle.class);
        if (tileCandle == null) {
            return false;
        }
        final boolean isLit = tileCandle.isLit();
        boolean flag = false;
        boolean toggleLitState = true;
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (!isLit) {
            if (heldItem.func_190926_b() || !BlockCandle.lightingItems.contains(heldItem.func_77973_b())) {
                toggleLitState = false;
            }
            else if (ItemStackUtil.equals((Block)this, heldItem) && isLit(heldItem)) {
                toggleLitState = true;
            }
        }
        if (!heldItem.func_190926_b()) {
            if (ItemStackUtil.equals((Block)this, heldItem)) {
                if (!isLit(heldItem)) {
                    if (heldItem.func_77978_p() != null && heldItem.func_77978_p().func_74764_b("colour")) {
                        tileCandle.setColour(heldItem.func_77978_p().func_74762_e("colour"));
                    }
                    else {
                        tileCandle.setColour(16777215);
                    }
                }
                else {
                    toggleLitState = true;
                }
                flag = true;
            }
            else {
                final boolean dyed = tryDye(heldItem, isLit, tileCandle);
                if (dyed) {
                    worldIn.func_175704_b(pos, pos);
                    toggleLitState = false;
                    flag = true;
                }
            }
        }
        if (toggleLitState) {
            tileCandle.setLit(!isLit);
            worldIn.func_175704_b(pos, pos);
            worldIn.field_72984_F.func_76320_a("checkLight");
            worldIn.func_175664_x(pos);
            worldIn.field_72984_F.func_76319_b();
            flag = true;
        }
        return flag;
    }
    
    private static boolean tryDye(final ItemStack held, final boolean isLit, final TileCandle tileCandle) {
        for (final Map.Entry<String, Integer> colour : BlockCandle.colours.entrySet()) {
            final String colourName = colour.getKey();
            for (final ItemStack stack : OreDictionary.getOres(colourName)) {
                if (OreDictionary.itemMatches(stack, held, true)) {
                    if (isLit) {
                        tileCandle.setColour(colour.getValue());
                    }
                    else {
                        tileCandle.addColour(colour.getValue());
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (!world.field_72995_K) {
            final ItemStack itemStack = this.getCandleDrop((IBlockAccess)world, pos);
            this.drop.set(itemStack);
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        ItemStack dropStack = this.drop.get();
        this.drop.remove();
        if (dropStack == null) {
            dropStack = this.getCandleDrop(world, pos);
        }
        drops.add((Object)dropStack);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return this.getCandleDrop((IBlockAccess)world, pos);
    }
    
    private ItemStack getCandleDrop(final IBlockAccess world, final BlockPos pos) {
        final TileCandle tileCandle = TileUtil.getTile(world, pos, TileCandle.class);
        if (tileCandle == null) {
            return new ItemStack((Block)this);
        }
        final int colour = tileCandle.getColour();
        final int newMeta = tileCandle.isLit() ? 1 : 0;
        final ItemStack itemStack = new ItemStack((Block)this, 1, newMeta);
        if (colour != 16777215) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("colour", colour);
            itemStack.func_77982_d(tag);
        }
        return itemStack;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileCandle tileCandle = TileUtil.getTile((IBlockAccess)world, pos, TileCandle.class);
        if (tileCandle != null) {
            final int colour = getColourValueFromItemStack(stack);
            final boolean isLit = isLit(stack);
            tileCandle.setColour(colour);
            tileCandle.setLit(isLit);
            if (tileCandle.isLit()) {
                world.field_72984_F.func_76320_a("checkLight");
                world.func_175664_x(pos);
                world.field_72984_F.func_76319_b();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final TileCandle tileCandle = TileUtil.getTile((IBlockAccess)worldIn, pos, TileCandle.class);
        if (tileCandle != null && tileCandle.isLit()) {
            super.func_180655_c(stateIn, worldIn, pos, rand);
        }
    }
    
    private static int getColourValueFromItemStack(final ItemStack itemStack) {
        int value = 16777215;
        if (itemStack.func_77978_p() != null) {
            final NBTTagCompound tag = itemStack.func_77978_p();
            if (tag.func_74764_b("colour")) {
                value = tag.func_74762_e("colour");
            }
        }
        return value;
    }
    
    public static boolean isLit(final ItemStack itemStack) {
        return itemStack.func_77952_i() > 0;
    }
    
    public static void addItemToLightingList(final Item item) {
        BlockCandle.lightingItems.add(item);
    }
    
    public ItemStack getUnlitCandle(final int amount) {
        return new ItemStack((Block)this, amount, 0);
    }
    
    public ItemStack getLitCandle(final int amount) {
        return new ItemStack((Block)this, amount, 1);
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (worldIn != null && pos != null) {
            final TileCandle tileCandle = TileUtil.getTile(worldIn, pos, TileCandle.class);
            if (tileCandle != null) {
                return tileCandle.getColour();
            }
        }
        return 16777215;
    }
    
    static {
        STATE = PropertyEnum.func_177709_a("state", (Class)State.class);
        colours = ImmutableMap.builder().put((Object)"dyeWhite", (Object)new Color(255, 255, 255).getRGB()).put((Object)"dyeOrange", (Object)new Color(219, 125, 62).getRGB()).put((Object)"dyeMagenta", (Object)new Color(255, 20, 255).getRGB()).put((Object)"dyeLightBlue", (Object)new Color(107, 138, 201).getRGB()).put((Object)"dyeYellow", (Object)new Color(255, 255, 20).getRGB()).put((Object)"dyeLime", (Object)new Color(20, 255, 20).getRGB()).put((Object)"dyePink", (Object)new Color(208, 132, 153).getRGB()).put((Object)"dyeGray", (Object)new Color(74, 74, 74).getRGB()).put((Object)"dyeLightGray", (Object)new Color(154, 161, 161).getRGB()).put((Object)"dyeCyan", (Object)new Color(20, 255, 255).getRGB()).put((Object)"dyePurple", (Object)new Color(126, 61, 181).getRGB()).put((Object)"dyeBlue", (Object)new Color(20, 20, 255).getRGB()).put((Object)"dyeBrown", (Object)new Color(79, 50, 31).getRGB()).put((Object)"dyeGreen", (Object)new Color(53, 70, 27).getRGB()).put((Object)"dyeRed", (Object)new Color(150, 52, 48).getRGB()).put((Object)"dyeBlack", (Object)new Color(20, 20, 20).getRGB()).build();
        lightingItems = new HashSet<Item>(Arrays.asList(Items.field_151033_d, Items.field_151145_ak, Item.func_150898_a(Blocks.field_150478_aa)));
    }
    
    enum State implements IStringSerializable
    {
        ON("on"), 
        OFF("off");
        
        private final String name;
        
        private State(final String name) {
            this.name = name;
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
