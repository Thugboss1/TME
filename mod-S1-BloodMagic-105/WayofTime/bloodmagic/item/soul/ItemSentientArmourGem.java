// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.soul;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import WayofTime.bloodmagic.item.armour.ItemSentientArmour;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IMeshProvider;
import net.minecraft.item.Item;

public class ItemSentientArmourGem extends Item implements IMeshProvider
{
    public ItemSentientArmourGem() {
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77655_b("bloodmagic.sentientArmourGem");
        this.func_77625_d(1);
    }
    
    public EnumDemonWillType getCurrentType(final ItemStack stack) {
        return EnumDemonWillType.DEFAULT;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        boolean hasSentientArmour = false;
        final NonNullList<ItemStack> armourInventory = (NonNullList<ItemStack>)player.field_71071_by.field_70460_b;
        for (final ItemStack armourStack : armourInventory) {
            if (armourStack != null && armourStack.func_77973_b() instanceof ItemSentientArmour) {
                hasSentientArmour = true;
            }
        }
        if (hasSentientArmour) {
            ItemSentientArmour.revertAllArmour(player);
        }
        else {
            final EnumDemonWillType type = PlayerDemonWillHandler.getLargestWillType(player);
            final double will = PlayerDemonWillHandler.getTotalDemonWill(type, player);
            ItemSentientArmour.convertPlayerArmour(type, will, player);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)player.func_184586_b(hand));
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return stack -> {
            boolean flag = false;
            final NonNullList<ItemStack> armourInventory = (NonNullList<ItemStack>)Minecraft.func_71410_x().field_71439_g.field_71071_by.field_70460_b;
            for (final ItemStack armourStack : armourInventory) {
                if (armourStack != null && armourStack.func_77973_b() instanceof ItemSentientArmour) {
                    flag = true;
                }
            }
            return new ModelResourceLocation(stack.func_77973_b().getRegistryName(), "type=" + (flag ? "" : "de") + "activated");
        };
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("type=activated");
        variants.accept("type=deactivated");
    }
}
