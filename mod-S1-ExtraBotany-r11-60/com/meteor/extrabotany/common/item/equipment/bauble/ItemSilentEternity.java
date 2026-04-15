// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import com.google.common.collect.HashMultimap;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import baubles.api.BaubleType;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.enchantment.EnchantmentFrostWalker;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.mana.IManaItem;

public class ItemSilentEternity extends ItemBaubleRelic implements IManaItem
{
    protected static final int MAX_MANA = 666;
    private static final String TAG_MANA = "mana";
    private static final String TAG_X = "posx";
    private static final String TAG_Y = "posy";
    private static final String TAG_Z = "posz";
    private static final String TAG_STOPTICKS = "stopticks";
    
    public ItemSilentEternity() {
        super("silenteternity");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onPlayerHeal(final LivingHealEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        if (BaublesApi.isBaubleEquipped(player, (Item)this) != -1) {
            event.setCanceled(true);
        }
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        this.addMana(stack, 666);
        if (!entity.field_70170_p.field_72995_K) {
            final boolean lastOnGround = entity.field_70122_E;
            entity.field_70122_E = true;
            EnchantmentFrostWalker.func_185266_a(entity, entity.field_70170_p, new BlockPos((Entity)entity), 4);
            ItemFrostStar.freezeLava(entity, entity.field_70170_p, new BlockPos((Entity)entity), 4);
            entity.field_70122_E = lastOnGround;
            if (this.getX(stack) == player.field_70165_t && this.getY(stack) == player.field_70163_u && this.getZ(stack) == player.field_70161_v) {
                this.setStopticks(stack, this.getStopticks(stack) + 1);
                if (this.getStopticks(stack) > 15) {
                    player.func_70606_j(Math.min(player.func_110138_aP(), player.func_110143_aJ() + 0.4f));
                    player.func_70690_d(new PotionEffect(ModPotions.eternity, 10));
                }
            }
            else {
                this.setStopticks(stack, 0);
            }
            this.setX(stack, player.field_70142_S);
            this.setY(stack, player.field_70137_T);
            this.setZ(stack, player.field_70136_U);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.TRINKET;
    }
    
    public static void setMana(final ItemStack stack, final int mana) {
        ItemNBTHelper.setInt(stack, "mana", mana);
    }
    
    public double getX(final ItemStack stack) {
        return ItemNBTHelper.getDouble(stack, "posx", 0.0);
    }
    
    public double getY(final ItemStack stack) {
        return ItemNBTHelper.getDouble(stack, "posy", 0.0);
    }
    
    public double getZ(final ItemStack stack) {
        return ItemNBTHelper.getDouble(stack, "posz", 0.0);
    }
    
    public void setX(final ItemStack stack, final double d) {
        ItemNBTHelper.setDouble(stack, "posx", d);
    }
    
    public void setY(final ItemStack stack, final double d) {
        ItemNBTHelper.setDouble(stack, "posy", d);
    }
    
    public void setZ(final ItemStack stack, final double d) {
        ItemNBTHelper.setDouble(stack, "posz", d);
    }
    
    public int getStopticks(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "stopticks", 0);
    }
    
    public void setStopticks(final ItemStack stack, final int i) {
        ItemNBTHelper.setInt(stack, "stopticks", i);
    }
    
    public int getMana(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "mana", 0);
    }
    
    public int getMaxMana(final ItemStack stack) {
        return 666;
    }
    
    public void addMana(final ItemStack stack, final int mana) {
        setMana(stack, Math.min(this.getMana(stack) + mana, this.getMaxMana(stack)));
    }
    
    public boolean canReceiveManaFromPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    public boolean canReceiveManaFromItem(final ItemStack stack, final ItemStack otherStack) {
        return false;
    }
    
    public boolean canExportManaToPool(final ItemStack stack, final TileEntity pool) {
        return false;
    }
    
    public boolean canExportManaToItem(final ItemStack stack, final ItemStack otherStack) {
        return true;
    }
    
    public boolean isNoExport(final ItemStack stack) {
        return false;
    }
    
    public void onEquippedOrLoadedIntoWorld(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111147_b((Multimap)attributes);
        }
    }
    
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111148_a((Multimap)attributes);
        }
    }
    
    void fillModifiers(final Multimap<String, AttributeModifier> attributes, final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        attributes.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "SILENTETERNITY", 1.0, 0).func_111168_a(false));
    }
}
