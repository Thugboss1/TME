// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import cofh.core.util.helpers.RecipeHelper;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import cofh.core.util.StateMapper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.api.core.ISecurable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import cofh.api.item.IPlacementUtilItem;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemSecurity extends ItemMulti implements IInitializer, IPlacementUtilItem
{
    public static ItemStack lock;
    
    public ItemSecurity() {
        super("thermalfoundation");
        this.func_77655_b("util");
        this.func_77637_a(ThermalFoundation.tabUtils);
        this.func_77627_a(true);
    }
    
    private boolean doLockUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos) {
        if (ServerHelper.isClientWorld(world)) {
            return false;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISecurable) {
            if (((ISecurable)tile).setOwner(player.func_146103_bH())) {
                ((ISecurable)tile).setAccess(ISecurable.AccessMode.PUBLIC);
                if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187649_bu, SoundCategory.PLAYERS, 0.5f, 0.8f);
                ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.cofh.secure.block.success", new Object[0]));
            }
            return true;
        }
        return false;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalfoundation.security.lock"));
        tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.offhandUse"));
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return player.func_175151_a(pos.func_177972_a(facing), facing, player.func_184586_b(hand)) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return this.doLockUse(player.func_184586_b(hand), player, world, pos) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper(this.modName, "util", this.name);
        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[0]);
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)mapper);
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            ModelLoader.setCustomModelResourceLocation((Item)this, (int)entry.getKey(), new ModelResourceLocation(this.modName + ":util", "type=" + entry.getValue().name));
        }
    }
    
    public boolean onBlockPlacement(final ItemStack stack, final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return this.doLockUse(stack, player, world, pos);
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("security"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemSecurity.lock = this.addItem(0, "lock");
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(ItemSecurity.lock, new Object[] { " S ", "SBS", "SSS", 'B', "ingotBronze", 'S', "nuggetSignalum" });
        return true;
    }
}
