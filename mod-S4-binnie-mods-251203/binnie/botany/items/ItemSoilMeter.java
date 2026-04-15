// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.items;

import net.minecraft.util.text.ITextComponent;
import binnie.botany.api.gardening.IGardeningManager;
import net.minecraft.block.Block;
import net.minecraft.util.text.TextComponentString;
import binnie.botany.api.gardening.IBlockSoil;
import binnie.botany.core.BotanyCore;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.gardening.EnumAcidity;
import net.minecraft.item.ItemStack;
import binnie.botany.CreativeTabBotany;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.Item;

public class ItemSoilMeter extends Item implements IItemModelRegister
{
    public ItemSoilMeter() {
        this.func_77637_a(CreativeTabBotany.INSTANCE);
        this.func_77655_b("botany.soil_meter");
        this.func_77625_d(1);
        this.setRegistryName("soil_meter");
    }
    
    public static String getPH(final ItemStack stack, final boolean withColor, final boolean byNeutralNone) {
        final EnumAcidity ph = EnumAcidity.values()[stack.func_77952_i() / 3];
        if (byNeutralNone && ph == EnumAcidity.NEUTRAL) {
            return "";
        }
        return TextFormatting.GRAY + I18N.localise("botany.ph") + ": " + EnumHelper.getLocalisedName(ph, withColor);
    }
    
    public static String getMoisture(final ItemStack stack, final boolean withColor, final boolean byNormalNone) {
        final EnumMoisture moisure = EnumMoisture.values()[stack.func_77952_i() % 3];
        if (byNormalNone && moisure == EnumMoisture.NORMAL) {
            return "";
        }
        return TextFormatting.GRAY + I18N.localise("botany.moisture") + ": " + EnumHelper.getLocalisedName(moisure, withColor);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        Block block = worldIn.func_180495_p(pos).func_177230_c();
        final IGardeningManager gardening = BotanyCore.getGardening();
        if (!gardening.isSoil(block)) {
            pos = pos.func_177977_b();
            block = worldIn.func_180495_p(pos).func_177230_c();
        }
        if (!gardening.isSoil(block)) {
            pos = pos.func_177977_b();
            block = worldIn.func_180495_p(pos).func_177230_c();
        }
        if (gardening.isSoil(block) && worldIn.field_72995_K) {
            final IBlockSoil soil = (IBlockSoil)block;
            final String info = I18N.localise("botany.soil.type") + ": " + EnumHelper.getLocalisedName(soil.getType(worldIn, pos), true) + ", " + TextFormatting.WHITE + I18N.localise("botany.moisture") + ": " + EnumHelper.getLocalisedName(soil.getMoisture(worldIn, pos), true) + ", " + TextFormatting.WHITE + I18N.localise("botany.ph") + ": " + EnumHelper.getLocalisedName(soil.getPH(worldIn, pos), true);
            final ITextComponent chat = (ITextComponent)new TextComponentString(info);
            player.func_146105_b(chat, false);
        }
        return EnumActionResult.SUCCESS;
    }
}
