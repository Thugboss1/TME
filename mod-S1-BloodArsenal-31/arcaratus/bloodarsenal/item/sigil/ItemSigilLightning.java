// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import WayofTime.bloodmagic.core.data.SoulTicket;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import arcaratus.bloodarsenal.ConfigHandler;
import net.minecraft.util.math.RayTraceResult;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import WayofTime.bloodmagic.util.helper.NumeralHelper;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemSigilLightning extends ItemSigilBase
{
    private int level;
    
    public ItemSigilLightning() {
        super("lightning");
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!world.field_72995_K) {
            if (player.func_70093_af()) {
                if (stack.func_77978_p().func_74762_e("Level") >= 5) {
                    stack.func_77978_p().func_74768_a("Level", 0);
                }
                else {
                    stack.func_77978_p().func_74768_a("Level", stack.func_77978_p().func_74762_e("Level") + 1);
                }
                this.level = stack.func_77978_p().func_74762_e("Level");
                player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect("chat.bloodarsenal.set_level", new Object[] { NumeralHelper.toRoman(stack.func_77978_p().func_74762_e("Level") + 1) })), true);
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
            if (!this.isUnusable(stack)) {
                final RayTraceResult rayTrace = BloodArsenalUtils.rayTrace(world, player, false);
                if (rayTrace != null && rayTrace.field_72313_a == RayTraceResult.Type.BLOCK) {
                    double x = rayTrace.field_72307_f.field_72450_a;
                    double y = rayTrace.field_72307_f.field_72448_b;
                    double z = rayTrace.field_72307_f.field_72449_c;
                    switch (rayTrace.field_178784_b) {
                        case DOWN: {
                            y -= 2.0;
                            break;
                        }
                        case NORTH: {
                            z -= 0.5;
                            break;
                        }
                        case SOUTH: {
                            z += 0.5;
                            break;
                        }
                        case WEST: {
                            x -= 0.5;
                            break;
                        }
                        case EAST: {
                            x += 0.5;
                            break;
                        }
                    }
                    final double multiplier = ConfigHandler.values.sigilLightningMultiplier;
                    int cost = 0;
                    switch (this.getLevel()) {
                        case 0: {
                            cost = (int)multiplier;
                            break;
                        }
                        case 1: {
                            cost = (int)(4.0 * multiplier);
                            break;
                        }
                        case 2: {
                            cost = (int)(7.0 * multiplier);
                            break;
                        }
                        case 3: {
                            cost = (int)(13.0 * multiplier);
                            break;
                        }
                        case 4: {
                            cost = (int)(29.0 * multiplier);
                            break;
                        }
                        case 5: {
                            cost = (int)(85.0 * multiplier);
                            break;
                        }
                        default: {
                            cost = 0;
                            break;
                        }
                    }
                    if (NetworkHelper.canSyphonFromContainer(stack, cost) || player.field_71075_bZ.field_75098_d) {
                        switch (this.getLevel()) {
                            case 0: {
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z, false));
                                break;
                            }
                            case 1: {
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 1.0, false));
                                break;
                            }
                            case 2: {
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z - 2.0, false));
                                break;
                            }
                            case 3: {
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z - 1.0, false));
                                break;
                            }
                            case 4: {
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 6.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 6.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z - 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 5.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 5.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 5.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 5.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z - 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z + 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z - 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z + 5.0, false));
                                break;
                            }
                            case 5: {
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 6.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 6.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z - 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 5.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 5.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 5.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 5.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z - 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z + 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z - 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z + 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 9.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 9.0, y, z, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z + 9.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x, y, z - 9.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 7.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 7.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 7.0, y, z + 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 7.0, y, z - 1.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z + 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 1.0, y, z - 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z + 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 1.0, y, z - 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 6.0, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 6.0, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 6.0, y, z + 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 6.0, y, z - 3.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z + 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 3.0, y, z - 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z + 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 3.0, y, z - 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 5.0, y, z + 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 5.0, y, z - 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 5.0, y, z + 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 5.0, y, z - 5.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 6.0, y, z + 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 6.0, y, z - 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 6.0, y, z + 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 6.0, y, z - 6.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 8.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 8.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 8.0, y, z + 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 8.0, y, z - 2.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z + 8.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 2.0, y, z - 8.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z + 8.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 2.0, y, z - 8.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 7.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 7.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 7.0, y, z + 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 7.0, y, z - 4.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z + 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x + 4.0, y, z - 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z + 7.0, false));
                                world.func_72942_c((Entity)new EntityLightningBolt(world, x - 4.0, y, z - 7.0, false));
                                break;
                            }
                        }
                        NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, cost));
                    }
                    else {
                        player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localize("chat.bloodarsenal.too_weak", new Object[0])), true);
                    }
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public int getLevel() {
        return this.level;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        tooltip.add(TextHelper.localize("tooltip.bloodarsenal.level", new Object[] { NumeralHelper.toRoman(this.getLevel() + 1) }));
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
}
