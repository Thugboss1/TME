// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.HashMap;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.init.Items;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import biomesoplenty.api.enums.BOPWoods;
import java.util.Map;
import net.minecraft.block.BlockDoor;

public class BlockBOPDoor extends BlockDoor implements IBOPBlock
{
    private static Map<BOPWoods, BlockBOPDoor> variantToBlock;
    protected BOPWoods wood;
    private Item doorItem;
    
    public Class<? extends ItemBlock> getItemClass() {
        return null;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[0];
    }
    
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockBOPDoor.field_176522_N };
    }
    
    public String getStateName(final IBlockState state) {
        return "";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public static BlockBOPDoor getBlock(final BOPWoods wood) {
        return BlockBOPDoor.variantToBlock.get(wood);
    }
    
    public BOPWoods getWood() {
        return this.wood;
    }
    
    public BlockBOPDoor(final BOPWoods wood) {
        super(Material.field_151575_d);
        this.func_149711_c(3.0f);
        this.setHarvestLevel("axe", 0);
        this.func_149672_a(SoundType.field_185848_a);
        this.wood = wood;
        BlockBOPDoor.variantToBlock.put(wood, this);
    }
    
    public void setDoorItem(final Item doorItem) {
        this.doorItem = doorItem;
    }
    
    public Item getDoorItem() {
        return (this.doorItem == null) ? Items.field_179570_aq : this.doorItem;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(this.getDoorItem(), 1);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return (state.func_177229_b((IProperty)BlockBOPDoor.field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) ? null : this.getDoorItem();
    }
    
    static {
        BlockBOPDoor.variantToBlock = new HashMap<BOPWoods, BlockBOPDoor>();
    }
}
