// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import cofh.core.util.helpers.RecipeHelper;
import cofh.thermalfoundation.init.TFProps;
import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.ITextComponent;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import cofh.core.util.helpers.ServerHelper;
import cofh.api.tileentity.IUpgradeable;
import cofh.api.core.ISecurable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemUpgrade extends ItemMulti implements IInitializer, IUpgradeItem
{
    private Int2ObjectOpenHashMap<UpgradeEntry> upgradeMap;
    public static ItemStack[] upgradeIncremental;
    public static ItemStack[] upgradeFull;
    public static ItemStack upgradeCreative;
    
    public ItemUpgrade() {
        super("thermalfoundation");
        this.upgradeMap = (Int2ObjectOpenHashMap<UpgradeEntry>)new Int2ObjectOpenHashMap();
        this.func_77655_b("upgrade");
        this.func_77637_a(ThermalFoundation.tabUtils);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        final IUpgradeItem.UpgradeType type = this.getUpgradeType(stack);
        switch (type) {
            case INCREMENTAL: {
                tooltip.add(StringHelper.getInfoText("info.thermalfoundation.upgrade.incremental.0"));
                tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.upgrade.incremental.1"));
                break;
            }
            case FULL: {
                tooltip.add(StringHelper.getInfoText("info.thermalfoundation.upgrade.full.0"));
                tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.upgrade.full.1"));
                break;
            }
            case CREATIVE: {
                tooltip.add(StringHelper.getInfoText("info.thermalfoundation.upgrade.creative.0"));
                tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.upgrade.creative.1"));
                break;
            }
        }
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (!block.hasTileEntity(state)) {
            return EnumActionResult.PASS;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISecurable && !((ISecurable)tile).canPlayerAccess(player)) {
            return EnumActionResult.PASS;
        }
        if (tile instanceof IUpgradeable) {
            if (!((IUpgradeable)tile).canUpgrade(stack)) {
                return EnumActionResult.PASS;
            }
            if (ServerHelper.isServerWorld(world)) {
                if (((IUpgradeable)tile).installUpgrade(stack)) {
                    if (!player.field_71075_bZ.field_75098_d) {
                        stack.func_190918_g(1);
                    }
                    player.field_70170_p.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187698_i, SoundCategory.PLAYERS, 0.6f, 1.0f);
                    ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.thermalfoundation.upgrade.install.success", new Object[0]));
                }
                else {
                    ChatHelper.sendIndexedChatMessageToPlayer(player, (ITextComponent)new TextComponentTranslation("chat.thermalfoundation.upgrade.install.failure", new Object[0]));
                }
                return EnumActionResult.SUCCESS;
            }
            if (((IUpgradeable)tile).canUpgrade(stack)) {
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public IUpgradeItem.UpgradeType getUpgradeType(final ItemStack stack) {
        return ((UpgradeEntry)this.upgradeMap.get(ItemHelper.getItemDamage(stack))).type;
    }
    
    public byte getUpgradeLevel(final ItemStack stack) {
        return ((UpgradeEntry)this.upgradeMap.get(ItemHelper.getItemDamage(stack))).level;
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("upgrade"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemUpgrade.upgradeIncremental = new ItemStack[4];
        for (int i = 0; i < 4; ++i) {
            final byte level = (byte)(i + 1);
            ItemUpgrade.upgradeIncremental[i] = this.addItem(i, "incremental" + level, EnumRarity.values()[level / 2]);
            this.addUpgradeEntry(i, IUpgradeItem.UpgradeType.INCREMENTAL, level);
        }
        ItemUpgrade.upgradeFull = new ItemStack[4];
        for (int i = 1; i < 4; ++i) {
            final byte level = (byte)(i + 1);
            ItemUpgrade.upgradeFull[i] = this.addItem(32 + i, "full" + level, EnumRarity.values()[level / 2]);
            this.addUpgradeEntry(32 + i, IUpgradeItem.UpgradeType.FULL, level);
        }
        ItemUpgrade.upgradeCreative = this.addItem(256, "creative", EnumRarity.EPIC);
        this.addUpgradeEntry(256, IUpgradeItem.UpgradeType.CREATIVE, (byte)4);
        return true;
    }
    
    public boolean initialize() {
        if (TFProps.disableUpgradeItems) {
            return false;
        }
        RecipeHelper.addShapedRecipe(ItemUpgrade.upgradeIncremental[0], new Object[] { " I ", "IGI", "DID", 'D', "dustRedstone", 'G', "gearBronze", 'I', "ingotInvar" });
        RecipeHelper.addShapedRecipe(ItemUpgrade.upgradeIncremental[1], new Object[] { " I ", "IGI", "DID", 'D', "blockGlassHardened", 'G', "gearSilver", 'I', "ingotElectrum" });
        RecipeHelper.addShapedRecipe(ItemUpgrade.upgradeIncremental[2], new Object[] { " I ", "IGI", "DID", 'D', "dustCryotheum", 'G', "gearElectrum", 'I', "ingotSignalum" });
        RecipeHelper.addShapedRecipe(ItemUpgrade.upgradeIncremental[3], new Object[] { " I ", "IGI", "DID", 'D', "dustPyrotheum", 'G', "gearLumium", 'I', "ingotEnderium" });
        RecipeHelper.addShapelessRecipe(ItemUpgrade.upgradeFull[1], new Object[] { ItemUpgrade.upgradeIncremental[0], ItemUpgrade.upgradeIncremental[1] });
        RecipeHelper.addShapelessRecipe(ItemUpgrade.upgradeFull[2], new Object[] { ItemUpgrade.upgradeFull[1], ItemUpgrade.upgradeIncremental[2] });
        RecipeHelper.addShapelessRecipe(ItemUpgrade.upgradeFull[2], new Object[] { ItemUpgrade.upgradeIncremental[0], ItemUpgrade.upgradeIncremental[1], ItemUpgrade.upgradeIncremental[2] });
        RecipeHelper.addShapelessRecipe(ItemUpgrade.upgradeFull[3], new Object[] { ItemUpgrade.upgradeFull[2], ItemUpgrade.upgradeIncremental[3] });
        RecipeHelper.addShapelessRecipe(ItemUpgrade.upgradeFull[3], new Object[] { ItemUpgrade.upgradeFull[1], ItemUpgrade.upgradeIncremental[2], ItemUpgrade.upgradeIncremental[3] });
        RecipeHelper.addShapelessRecipe(ItemUpgrade.upgradeFull[3], new Object[] { ItemUpgrade.upgradeIncremental[0], ItemUpgrade.upgradeIncremental[1], ItemUpgrade.upgradeIncremental[2], ItemUpgrade.upgradeIncremental[3] });
        return true;
    }
    
    private void addUpgradeEntry(final int metadata, final IUpgradeItem.UpgradeType type, final byte level) {
        this.upgradeMap.put(metadata, (Object)new UpgradeEntry(type, level));
    }
    
    public class UpgradeEntry
    {
        public final IUpgradeItem.UpgradeType type;
        public final byte level;
        
        UpgradeEntry(final IUpgradeItem.UpgradeType type, final byte level) {
            this.type = type;
            this.level = level;
        }
    }
}
