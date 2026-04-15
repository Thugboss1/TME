// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.common.util.biome.BiomeUtils;
import net.minecraft.util.text.TextFormatting;
import org.apache.commons.lang3.text.WordUtils;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class ItemBiomeFinder extends Item
{
    public ItemBiomeFinder() {
        this.func_185043_a(new ResourceLocation("frame"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(@Nonnull final ItemStack stack, final World world, final EntityLivingBase entity) {
                if (entity == null) {
                    return 0.0f;
                }
                final NBTTagCompound nbt = stack.func_77978_p();
                if (nbt == null || !nbt.func_74764_b("biomeIDToFind")) {
                    return 0.08f;
                }
                if (nbt.func_74764_b("searchStarted")) {
                    return this.getFlashingFrame(entity);
                }
                if (nbt.func_74767_n("found")) {
                    final int posX = nbt.func_74762_e("posX");
                    final int posZ = nbt.func_74762_e("posZ");
                    return this.getFrameForPositionRelativeToPlayer(entity, posX, posZ);
                }
                return 0.09f;
            }
            
            private float getFlashingFrame(final EntityLivingBase entity) {
                return (entity.field_70173_aa % 2 == 0) ? 0.1f : 0.11f;
            }
            
            private float getFrameForPositionRelativeToPlayer(final EntityLivingBase entity, final int biomePosX, final int biomePosZ) {
                final double xDiff = biomePosX - entity.field_70165_t;
                final double zDiff = biomePosZ - entity.field_70161_v;
                final double angleDiff = Math.atan2(zDiff, xDiff) * 180.0 / 3.141592653589793 + 270.0 - entity.field_70177_z;
                final int sector = (int)Math.floor((angleDiff + 22.5) / 45.0);
                return (sector % 8 + 8) % 8 / 100.0f;
            }
        });
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (nbt.func_74767_n("found")) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (nbt.func_74764_b("searchStarted") && world.func_72820_D() - nbt.func_74763_f("searchStarted") < 100L) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!nbt.func_74764_b("biomeIDToFind")) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        final Biome biomeToFind = Biome.func_150568_d(nbt.func_74762_e("biomeIDToFind"));
        writeNBTSearching(nbt, world);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (biomeToFind != null && biomeToFind.getRegistryName() != null) {
            final String biomeName = WordUtils.capitalize(biomeToFind.getRegistryName().func_110623_a());
            sendChatMessage(player, "biome_finder.searching", biomeName, TextFormatting.DARK_PURPLE);
            final BlockPos pos = BiomeUtils.spiralOutwardsLookingForBiome(world, biomeToFind, player.field_70165_t, player.field_70161_v);
            if (pos == null) {
                sendChatMessage(player, "biome_finder.not_found", biomeName, TextFormatting.RED);
                writeNBTNotFound(nbt);
            }
            else {
                sendChatMessage(player, "biome_finder.found", biomeName, TextFormatting.GREEN);
                writeNBTFound(nbt, pos);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack.func_77946_l());
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    private static void sendChatMessage(final EntityPlayer player, final String msg, final Object format, final TextFormatting color) {
        final TextComponentTranslation chatComponent = new TextComponentTranslation(msg, new Object[] { format });
        chatComponent.func_150256_b().func_150238_a(color);
        player.func_145747_a((ITextComponent)chatComponent);
    }
    
    private static void writeNBTSearching(final NBTTagCompound nbt, final World world) {
        nbt.func_74757_a("found", false);
        nbt.func_74772_a("searchStarted", world.func_72820_D());
        nbt.func_82580_o("posX");
        nbt.func_82580_o("posZ");
    }
    
    private static void writeNBTFound(final NBTTagCompound nbt, final BlockPos pos) {
        nbt.func_74757_a("found", true);
        nbt.func_82580_o("searchStarted");
        nbt.func_74768_a("posX", pos.func_177958_n());
        nbt.func_74768_a("posZ", pos.func_177952_p());
    }
    
    private static void writeNBTNotFound(final NBTTagCompound nbt) {
        nbt.func_74757_a("found", false);
        nbt.func_82580_o("searchStarted");
        nbt.func_82580_o("posX");
        nbt.func_82580_o("posZ");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemStack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        if (!itemStack.func_77942_o()) {
            return;
        }
        final NBTTagCompound nbt = itemStack.func_77978_p();
        if (nbt != null && nbt.func_74764_b("biomeIDToFind")) {
            final Biome biomeToFind = Biome.func_150568_d(nbt.func_74762_e("biomeIDToFind"));
            if (biomeToFind != null) {
                tooltip.add(biomeToFind.func_185359_l());
            }
        }
    }
}
