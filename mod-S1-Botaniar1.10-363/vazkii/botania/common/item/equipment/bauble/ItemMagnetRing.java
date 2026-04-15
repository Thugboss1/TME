// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import com.google.common.collect.Lists;
import net.minecraft.world.World;
import baubles.api.BaubleType;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import vazkii.botania.api.item.IRelic;
import vazkii.botania.api.mana.IManaItem;
import java.util.Iterator;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.helper.MathHelper;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.entity.Entity;
import vazkii.botania.common.block.subtile.functional.SubTileSolegnolia;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.api.BotaniaAPI;
import baubles.api.BaublesApi;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class ItemMagnetRing extends ItemBauble
{
    private static final String TAG_COOLDOWN = "cooldown";
    private static final List<ResourceLocation> BLACKLIST;
    private final int range;
    
    public ItemMagnetRing() {
        this("magnetRing", 6);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public ItemMagnetRing(final String name, final int range) {
        super(name);
        this.range = range;
        this.func_185043_a(new ResourceLocation("botania", "on"), (stack, worldIn, entityIn) -> (getCooldown(stack) <= 0) ? 1.0f : 0.0f);
    }
    
    @SubscribeEvent
    public void onTossItem(final ItemTossEvent event) {
        final IItemHandler inv = (IItemHandler)BaublesApi.getBaublesHandler(event.getPlayer());
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stack = inv.getStackInSlot(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemMagnetRing) {
                setCooldown(stack, 100);
                BotaniaAPI.internalHandler.sendBaubleUpdatePacket(event.getPlayer(), i);
            }
        }
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase living) {
        super.onWornTick(stack, living);
        if (living instanceof EntityPlayer && ((EntityPlayer)living).func_175149_v()) {
            return;
        }
        final int cooldown = getCooldown(stack);
        if (SubTileSolegnolia.hasSolegnoliaAround((Entity)living)) {
            if (cooldown < 0) {
                setCooldown(stack, 2);
            }
            return;
        }
        if (cooldown <= 0) {
            if (living.func_70093_af() == ConfigHandler.invertMagnetRing) {
                final double x = living.field_70165_t;
                final double y = living.field_70163_u + 0.75;
                final double z = living.field_70161_v;
                final List<EntityItem> items = living.field_70170_p.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(x - this.range, y - this.range, z - this.range, x + this.range, y + this.range, z + this.range));
                int pulled = 0;
                for (final EntityItem item : items) {
                    if (this.canPullItem(item)) {
                        if (pulled > 200) {
                            break;
                        }
                        MathHelper.setEntityMotionFromVector((Entity)item, new Vector3(x, y, z), 0.45f);
                        if (living.field_70170_p.field_72995_K) {
                            final boolean red = living.field_70170_p.field_73012_v.nextBoolean();
                            Botania.proxy.sparkleFX(item.field_70165_t, item.field_70163_u, item.field_70161_v, red ? 1.0f : 0.0f, 0.0f, red ? 0.0f : 1.0f, 1.0f, 3);
                        }
                        ++pulled;
                    }
                }
            }
        }
        else {
            setCooldown(stack, cooldown - 1);
        }
    }
    
    private boolean canPullItem(final EntityItem item) {
        if (item.field_70128_L || item.field_145804_b >= 40 || SubTileSolegnolia.hasSolegnoliaAround((Entity)item) || item.getEntityData().func_74767_n("PreventRemoteMovement")) {
            return false;
        }
        final ItemStack stack = item.func_92059_d();
        if (stack.func_190926_b() || stack.func_77973_b() instanceof IManaItem || stack.func_77973_b() instanceof IRelic || ItemMagnetRing.BLACKLIST.contains(Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())) || BotaniaAPI.isItemBlacklistedFromMagnet(stack)) {
            return false;
        }
        final BlockPos pos = new BlockPos((Entity)item);
        return !BotaniaAPI.isBlockBlacklistedFromMagnet(item.field_70170_p.func_180495_p(pos)) && !BotaniaAPI.isBlockBlacklistedFromMagnet(item.field_70170_p.func_180495_p(pos.func_177977_b()));
    }
    
    public static int getCooldown(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "cooldown", 0);
    }
    
    public static void setCooldown(final ItemStack stack, final int cooldown) {
        ItemNBTHelper.setInt(stack, "cooldown", cooldown);
    }
    
    public static void addItemToBlackList(final String item) {
        ItemMagnetRing.BLACKLIST.add(new ResourceLocation(item));
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    static {
        BLACKLIST = Lists.newArrayList((Object[])new ResourceLocation[] { new ResourceLocation("appliedenergistics2", "crystal_seed") });
    }
}
