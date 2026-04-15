// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import java.util.Random;
import net.minecraft.item.EnumRarity;
import blusunrize.immersiveengineering.api.Lib;
import net.minecraft.util.math.MathHelper;
import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.function.DoubleBinaryOperator;
import java.util.function.Function;
import java.util.function.DoublePredicate;
import javax.annotation.ParametersAreNonnullByDefault;
import blusunrize.immersiveengineering.common.gui.ContainerRevolver;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumHandSide;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.HashSet;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandlerModifiable;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import blusunrize.immersiveengineering.common.util.ListUtils;
import org.apache.commons.lang3.tuple.Triple;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageSpeedloaderSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import blusunrize.immersiveengineering.common.CommonProxy;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.Map;
import com.google.common.collect.ArrayListMultimap;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.HashMap;
import java.util.UUID;
import blusunrize.immersiveengineering.api.tool.ITool;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;

public class ItemRevolver extends ItemUpgradeableTool implements IOBJModelCallback<ItemStack>, ITool, IEItemInterfaces.IGuiItem, IEItemInterfaces.IBulletContainer
{
    public static UUID speedModUUID;
    public static UUID luckModUUID;
    public HashMap<String, TextureAtlasSprite> revolverIcons;
    public TextureAtlasSprite revolverDefaultTexture;
    private static final String[][] groups;
    private static final Matrix4 matOpen;
    private static final Matrix4 matClose;
    private static final Matrix4 matCylinder;
    public static final ArrayListMultimap<String, SpecialRevolver> specialRevolvers;
    public static final Map<String, SpecialRevolver> specialRevolversByTag;
    
    public ItemRevolver() {
        super("revolver", 1, "REVOLVER", new String[0]);
        this.revolverIcons = new HashMap<String, TextureAtlasSprite>();
    }
    
    public void stichRevolverTextures(final TextureMap map) {
        this.revolverDefaultTexture = ApiUtils.getRegisterSprite(map, "immersiveengineering:revolvers/revolver");
        for (final String key : ItemRevolver.specialRevolversByTag.keySet()) {
            if (!key.isEmpty() && !ItemRevolver.specialRevolversByTag.get(key).tag.isEmpty()) {
                int split = key.lastIndexOf("_");
                if (split < 0) {
                    split = key.length();
                }
                this.revolverIcons.put(key, ApiUtils.getRegisterSprite(map, "immersiveengineering:revolvers/revolver_" + key.substring(0, split).toLowerCase()));
            }
        }
    }
    
    @Override
    public int getGuiID(final ItemStack stack) {
        return 65;
    }
    
    @Override
    public boolean isTool(final ItemStack item) {
        return true;
    }
    
    @Nullable
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        NBTTagCompound ret = super.getNBTShareTag(stack);
        if (ret == null) {
            ret = new NBTTagCompound();
        }
        else {
            ret = ret.func_74737_b();
        }
        final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (handler != null) {
            final NonNullList<ItemStack> bullets = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getBulletCount(stack), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < this.getBulletCount(stack); ++i) {
                bullets.set(i, (Object)handler.getStackInSlot(i));
            }
            ret.func_74782_a("bullets", (NBTBase)Utils.writeInventory((Collection<ItemStack>)bullets));
        }
        return ret;
    }
    
    @Override
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        if (!stack.func_190926_b()) {
            return (ICapabilityProvider)new IEItemStackHandler(stack) {
                final CapabilityShader.ShaderWrapper_Item shaders = new CapabilityShader.ShaderWrapper_Item("immersiveengineering:revolver", stack);
                
                @Override
                public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                    return capability == CapabilityShader.SHADER_CAPABILITY || super.hasCapability(capability, facing);
                }
                
                @Override
                public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
                    if (capability == CapabilityShader.SHADER_CAPABILITY) {
                        return (T)this.shaders;
                    }
                    return super.getCapability(capability, facing);
                }
            };
        }
        return null;
    }
    
    @Override
    public int getSlotCount(final ItemStack stack) {
        return 21;
    }
    
    @Override
    public Slot[] getWorkbenchSlots(final Container container, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        return new Slot[] { (Slot)new IESlot.Upgrades(container, inv, 18, 80, 32, "REVOLVER", stack, true), (Slot)new IESlot.Upgrades(container, inv, 19, 100, 32, "REVOLVER", stack, true) };
    }
    
    @Override
    public boolean canModify(final ItemStack stack) {
        return stack.func_77960_j() != 1;
    }
    
    @Override
    public void removeFromWorkbench(final EntityPlayer player, final ItemStack stack) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (inv != null && !inv.getStackInSlot(18).func_190926_b() && !inv.getStackInSlot(19).func_190926_b()) {
            Utils.unlockIEAdvancement(player, "main/upgrade_revolver");
        }
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77952_i() != 1) {
            final String tag = this.getRevolverDisplayTag(stack);
            if (!tag.isEmpty()) {
                return this.func_77658_a() + "." + tag;
            }
        }
        return super.func_77667_c(stack);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        final String tag = this.getRevolverDisplayTag(stack);
        if (!tag.isEmpty()) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.revolver." + tag, new Object[0]));
        }
        else if (ItemNBTHelper.hasKey(stack, "flavour")) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.revolver." + ItemNBTHelper.getString(stack, "flavour"), new Object[0]));
        }
        else if (stack.func_77960_j() == 0) {
            list.add(I18n.func_135052_a("desc.immersiveengineering.flavour.revolver", new Object[0]));
        }
        final NBTTagCompound perks = this.getPerks(stack);
        for (final String key : perks.func_150296_c()) {
            final RevolverPerk perk = RevolverPerk.get(key);
            if (perk != null) {
                list.add(" " + perk.getDisplayString(perks.func_74769_h(key)));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this));
        }
    }
    
    public Multimap getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap multimap = super.getAttributeModifiers(slot, stack);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            if (this.getUpgrades(stack).func_74767_n("fancyAnimation")) {
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemRevolver.field_185050_h, "Weapon modifier", -2.0, 0));
            }
            final double melee = this.getUpgradeValue_d(stack, "melee");
            if (melee != 0.0) {
                multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemRevolver.field_111210_e, "Weapon modifier", melee, 0));
                multimap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemRevolver.field_185050_h, "Weapon modifier", -2.4000000953674316, 0));
            }
        }
        if (slot.func_188453_a() == EntityEquipmentSlot.Type.HAND) {
            final double speed = this.getUpgradeValue_d(stack, "speed");
            if (speed != 0.0) {
                multimap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(ItemRevolver.speedModUUID, "Weapon modifier", speed, 1));
            }
            final double luck = this.getUpgradeValue_d(stack, RevolverPerk.LUCK.getNBTKey());
            if (luck != 0.0) {
                multimap.put((Object)SharedMonsterAttributes.field_188792_h.func_111108_a(), (Object)new AttributeModifier(ItemRevolver.luckModUUID, "Weapon modifier", luck, 1));
            }
        }
        return multimap;
    }
    
    @Override
    public void func_77663_a(final ItemStack stack, final World world, final Entity ent, final int slot, final boolean inHand) {
        super.func_77663_a(stack, world, ent, slot, inHand);
        if (ItemNBTHelper.hasKey(stack, "reload")) {
            final int reload = ItemNBTHelper.getInt(stack, "reload") - 1;
            if (reload <= 0) {
                ItemNBTHelper.remove(stack, "reload");
            }
            else {
                ItemNBTHelper.setInt(stack, "reload", reload);
            }
        }
        if (ItemNBTHelper.hasKey(stack, "cooldown")) {
            final int cooldown = ItemNBTHelper.getInt(stack, "cooldown") - 1;
            if (cooldown <= 0) {
                ItemNBTHelper.remove(stack, "cooldown");
            }
            else {
                ItemNBTHelper.setInt(stack, "cooldown", cooldown);
            }
        }
    }
    
    public EnumAction func_77661_b(final ItemStack p_77661_1_) {
        return EnumAction.BOW;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack revolver = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            if (player.func_70093_af()) {
                CommonProxy.openGuiForItem(player, (hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND);
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)revolver);
            }
            if (player.func_184825_o(1.0f) >= 1.0f) {
                if (this.getUpgrades(revolver).func_74767_n("nerf")) {
                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 1.0f, 0.6f);
                }
                else {
                    if (this.getShootCooldown(revolver) > 0 || ItemNBTHelper.hasKey(revolver, "reload")) {
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)revolver);
                    }
                    final NonNullList<ItemStack> bullets = this.getBullets(revolver);
                    if (this.isEmpty(revolver, false)) {
                        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                            final ItemStack stack = player.field_71071_by.func_70301_a(i);
                            if (stack.func_77973_b() instanceof ItemSpeedloader && !((ItemSpeedloader)stack.func_77973_b()).isEmpty(stack)) {
                                for (final ItemStack b : bullets) {
                                    if (!b.func_190926_b()) {
                                        world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, b));
                                    }
                                }
                                this.setBullets(revolver, ((ItemSpeedloader)stack.func_77973_b()).getContainedItems(stack), true);
                                ((ItemSpeedloader)stack.func_77973_b()).setContainedItems(stack, (NonNullList<ItemStack>)NonNullList.func_191197_a(8, (Object)ItemStack.field_190927_a));
                                player.field_71071_by.func_70296_d();
                                if (player instanceof EntityPlayerMP) {
                                    ImmersiveEngineering.packetHandler.sendTo((IMessage)new MessageSpeedloaderSync(i, hand), (EntityPlayerMP)player);
                                }
                                ItemNBTHelper.setInt(revolver, "reload", 60);
                                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)revolver);
                            }
                        }
                    }
                    if (!ItemNBTHelper.hasKey(revolver, "reload")) {
                        if (!((ItemStack)bullets.get(0)).func_190926_b() && ((ItemStack)bullets.get(0)).func_77973_b() instanceof ItemBullet && ItemNBTHelper.hasKey((ItemStack)bullets.get(0), "bullet")) {
                            final String key = ItemNBTHelper.getString((ItemStack)bullets.get(0), "bullet");
                            final BulletHandler.IBullet bullet = BulletHandler.getBullet(key);
                            if (bullet != null) {
                                final Vec3d vec = player.func_70040_Z();
                                final boolean electro = this.getUpgrades(revolver).func_74767_n("electro");
                                final int count = bullet.getProjectileCount(player);
                                if (count == 1) {
                                    final Entity entBullet = this.getBullet(player, vec, vec, key, (ItemStack)bullets.get(0), electro);
                                    player.field_70170_p.func_72838_d(bullet.getProjectile(player, (ItemStack)bullets.get(0), entBullet, electro));
                                }
                                else {
                                    for (int j = 0; j < count; ++j) {
                                        final Vec3d vecDir = vec.func_72441_c(player.func_70681_au().nextGaussian() * 0.1, player.func_70681_au().nextGaussian() * 0.1, player.func_70681_au().nextGaussian() * 0.1);
                                        final Entity entBullet2 = this.getBullet(player, vec, vecDir, key, (ItemStack)bullets.get(0), electro);
                                        player.field_70170_p.func_72838_d(bullet.getProjectile(player, (ItemStack)bullets.get(0), entBullet2, electro));
                                    }
                                }
                                bullets.set(0, (Object)bullet.getCasing((ItemStack)bullets.get(0)).func_77946_l());
                                float noise = 0.5f;
                                if (this.hasUpgradeValue(revolver, RevolverPerk.NOISE.getNBTKey())) {
                                    noise *= (float)this.getUpgradeValue_d(revolver, RevolverPerk.NOISE.getNBTKey());
                                }
                                Utils.attractEnemies((EntityLivingBase)player, 64.0f * noise);
                                SoundEvent sound = bullet.getSound();
                                if (sound == null) {
                                    sound = IESounds.revolverFire;
                                }
                                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, sound, SoundCategory.PLAYERS, noise, 1.0f);
                            }
                            else {
                                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187685_dH, SoundCategory.PLAYERS, 1.0f, 1.0f);
                            }
                        }
                        else {
                            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187685_dH, SoundCategory.PLAYERS, 1.0f, 1.0f);
                        }
                        this.rotateCylinder(revolver, player, true, bullets);
                        ItemNBTHelper.setInt(revolver, "cooldown", this.getMaxShootCooldown(revolver));
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)revolver);
                    }
                }
            }
        }
        else if (!player.func_70093_af() && revolver.func_77952_i() == 0) {
            if (this.getShootCooldown(revolver) > 0 || ItemNBTHelper.hasKey(revolver, "reload")) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)revolver);
            }
            final NonNullList<ItemStack> bullets = this.getBullets(revolver);
            if (!((ItemStack)bullets.get(0)).func_190926_b() && ((ItemStack)bullets.get(0)).func_77973_b() instanceof ItemBullet && ItemNBTHelper.hasKey((ItemStack)bullets.get(0), "bullet")) {
                final Triple<ItemStack, ShaderRegistry.ShaderRegistryEntry, ShaderCase> shader = ShaderRegistry.getStoredShaderAndCase(revolver);
                if (shader != null) {
                    final Vec3d pos = Utils.getLivingFrontPos((EntityLivingBase)player, 0.75, player.field_70131_O * 0.75, (hand == EnumHand.MAIN_HAND) ? player.func_184591_cq() : player.func_184591_cq().func_188468_a(), false, 1.0f);
                    ((ShaderRegistry.ShaderRegistryEntry)shader.getMiddle()).getEffectFunction().execute(world, (ItemStack)shader.getLeft(), revolver, ((ShaderCase)shader.getRight()).getShaderType(), pos, player.func_189651_aD(), 0.125f);
                }
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)revolver);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)revolver);
    }
    
    public int getShootCooldown(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "cooldown");
    }
    
    public int getMaxShootCooldown(final ItemStack stack) {
        if (this.hasUpgradeValue(stack, RevolverPerk.COOLDOWN.getNBTKey())) {
            return (int)Math.ceil(15.0 * this.getUpgradeValue_d(stack, RevolverPerk.COOLDOWN.getNBTKey()));
        }
        return 15;
    }
    
    @Override
    public int getBulletCount(final ItemStack revolver) {
        return 8 + this.getUpgrades(revolver).func_74762_e("bullets");
    }
    
    @Override
    public NonNullList<ItemStack> getBullets(final ItemStack revolver, boolean remote) {
        if (!remote && this.isEmpty(revolver, true)) {
            remote = true;
        }
        else if (remote && !ItemNBTHelper.hasKey(revolver, "bullets")) {
            remote = false;
        }
        if (!remote) {
            return ListUtils.fromItems(this.getContainedItems(revolver).subList(0, this.getBulletCount(revolver)));
        }
        return Utils.readInventory(ItemNBTHelper.getTag(revolver).func_150295_c("bullets", 10), this.getBulletCount(revolver));
    }
    
    EntityRevolvershot getBullet(final EntityPlayer player, final Vec3d vecSpawn, final Vec3d vecDir, final String type, final ItemStack stack, final boolean electro) {
        final EntityRevolvershot bullet = new EntityRevolvershot(player.field_70170_p, (EntityLivingBase)player, vecDir.field_72450_a * 1.5, vecDir.field_72448_b * 1.5, vecDir.field_72449_c * 1.5, type, stack);
        bullet.field_70159_w = vecDir.field_72450_a * 2.0;
        bullet.field_70181_x = vecDir.field_72448_b * 2.0;
        bullet.field_70179_y = vecDir.field_72449_c * 2.0;
        bullet.bulletElectro = electro;
        return bullet;
    }
    
    public void setBullets(final ItemStack revolver, final NonNullList<ItemStack> bullets, final boolean ignoreExtendedMag) {
        final IItemHandlerModifiable inv = (IItemHandlerModifiable)revolver.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        assert inv != null;
        for (int i = 0; i < 18; ++i) {
            inv.setStackInSlot(i, ItemStack.field_190927_a);
        }
        if (ignoreExtendedMag && this.getUpgrades(revolver).func_74762_e("bullets") > 0) {
            for (int i = 0; i < bullets.size(); ++i) {
                inv.setStackInSlot((i < 2) ? i : (i + this.getUpgrades(revolver).func_74762_e("bullets")), (ItemStack)bullets.get(i));
            }
        }
        else {
            for (int i = 0; i < bullets.size(); ++i) {
                inv.setStackInSlot(i, (ItemStack)bullets.get(i));
            }
        }
    }
    
    public void rotateCylinder(final ItemStack revolver, final EntityPlayer player, final boolean forward, final NonNullList<ItemStack> bullets) {
        final NonNullList<ItemStack> cycled = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getBulletCount(revolver), (Object)ItemStack.field_190927_a);
        final int offset = forward ? -1 : 1;
        for (int i = 0; i < cycled.size(); ++i) {
            cycled.set((i + offset + cycled.size()) % cycled.size(), bullets.get(i));
        }
        this.setBullets(revolver, cycled, false);
        player.field_71071_by.func_70296_d();
    }
    
    public void rotateCylinder(final ItemStack revolver, final EntityPlayer player, final boolean forward) {
        final NonNullList<ItemStack> bullets = this.getBullets(revolver);
        this.rotateCylinder(revolver, player, forward, bullets);
    }
    
    public boolean isEmpty(final ItemStack stack, final boolean allowCasing) {
        final IItemHandler inv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (inv != null) {
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack b = inv.getStackInSlot(i);
                if (!b.func_190926_b() && b.func_77973_b() instanceof ItemBullet && (allowCasing || ItemNBTHelper.hasKey(b, "bullet"))) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public NBTTagCompound getUpgradeBase(final ItemStack stack) {
        return ItemNBTHelper.getTagCompound(stack, "baseUpgrades");
    }
    
    public String getRevolverDisplayTag(final ItemStack revolver) {
        final String tag = ItemNBTHelper.getString(revolver, "elite");
        if (!tag.isEmpty()) {
            int split = tag.lastIndexOf("_");
            if (split < 0) {
                split = tag.length();
            }
            return tag.substring(0, split);
        }
        return "";
    }
    
    public NBTTagCompound getPerks(final ItemStack stack) {
        return ItemNBTHelper.getTagCompound(stack, "perks");
    }
    
    public boolean hasUpgradeValue(final ItemStack stack, final String key) {
        return this.getUpgrades(stack).func_74764_b(key) || this.getPerks(stack).func_74764_b(key);
    }
    
    public double getUpgradeValue_d(final ItemStack stack, final String key) {
        return this.getUpgrades(stack).func_74769_h(key) + this.getPerks(stack).func_74769_h(key);
    }
    
    public void func_77622_d(final ItemStack stack, final World world, final EntityPlayer player) {
        if (stack.func_190926_b() || player == null) {
            return;
        }
        if (stack.func_77952_i() == 1) {
            return;
        }
        final String uuid = player.func_110124_au().toString();
        if (ItemRevolver.specialRevolvers.containsKey((Object)uuid)) {
            final ArrayList<SpecialRevolver> list = new ArrayList<SpecialRevolver>(ItemRevolver.specialRevolvers.get((Object)uuid));
            if (!list.isEmpty()) {
                list.add(null);
                final String existingTag = ItemNBTHelper.getString(stack, "elite");
                if (existingTag.isEmpty()) {
                    this.applySpecialCrafting(stack, list.get(0));
                }
                else {
                    int i;
                    for (i = 0; i < list.size() && (list.get(i) == null || !existingTag.equals(list.get(i).tag)); ++i) {}
                    final int next = (i + 1) % list.size();
                    this.applySpecialCrafting(stack, list.get(next));
                }
            }
        }
        this.recalculateUpgrades(stack);
    }
    
    public void applySpecialCrafting(final ItemStack stack, final SpecialRevolver r) {
        if (r == null) {
            ItemNBTHelper.remove(stack, "elite");
            ItemNBTHelper.remove(stack, "flavour");
            ItemNBTHelper.remove(stack, "baseUpgrades");
            return;
        }
        if (r.tag != null && !r.tag.isEmpty()) {
            ItemNBTHelper.setString(stack, "elite", r.tag);
        }
        if (r.flavour != null && !r.flavour.isEmpty()) {
            ItemNBTHelper.setString(stack, "flavour", r.flavour);
        }
        final NBTTagCompound baseUpgrades = new NBTTagCompound();
        for (final Map.Entry<String, Object> e : r.baseUpgrades.entrySet()) {
            if (e.getValue() instanceof Boolean) {
                baseUpgrades.func_74757_a((String)e.getKey(), (boolean)e.getValue());
            }
            else if (e.getValue() instanceof Integer) {
                baseUpgrades.func_74768_a((String)e.getKey(), (int)e.getValue());
            }
            else if (e.getValue() instanceof Float) {
                baseUpgrades.func_74780_a((String)e.getKey(), (double)e.getValue());
            }
            else if (e.getValue() instanceof Double) {
                baseUpgrades.func_74780_a((String)e.getKey(), (double)e.getValue());
            }
            else {
                if (!(e.getValue() instanceof String)) {
                    continue;
                }
                baseUpgrades.func_74778_a((String)e.getKey(), (String)e.getValue());
            }
        }
        ItemNBTHelper.setTagCompound(stack, "baseUpgrades", baseUpgrades);
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    @Override
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        if (slotChanged) {
            return true;
        }
        if (super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged)) {
            return true;
        }
        if (oldStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null) && newStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapperOld = (CapabilityShader.ShaderWrapper)oldStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            final CapabilityShader.ShaderWrapper wrapperNew = (CapabilityShader.ShaderWrapper)newStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (!ItemStack.func_77989_b(wrapperOld.getShaderItem(), wrapperNew.getShaderItem())) {
                return true;
            }
        }
        return (ItemNBTHelper.hasKey(oldStack, "elite") || ItemNBTHelper.hasKey(newStack, "elite")) && !ItemNBTHelper.getString(oldStack, "elite").equals(ItemNBTHelper.getString(newStack, "elite"));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getTextureReplacement(final ItemStack stack, final String material) {
        final String tag = ItemNBTHelper.getString(stack, "elite");
        if (!tag.isEmpty()) {
            return this.revolverIcons.get(tag);
        }
        return this.revolverDefaultTexture;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldRenderGroup(final ItemStack stack, final String group) {
        if (group.equals("frame") || group.equals("cylinder") || group.equals("barrel") || group.equals("cosmetic_compensator")) {
            return true;
        }
        final HashSet<String> render = new HashSet<String>();
        final String tag = ItemNBTHelper.getString(stack, "elite");
        final String flavour = ItemNBTHelper.getString(stack, "flavour");
        if (tag != null && !tag.isEmpty() && ItemRevolver.specialRevolversByTag.containsKey(tag)) {
            final SpecialRevolver r = ItemRevolver.specialRevolversByTag.get(tag);
            if (r != null && r.renderAdditions != null) {
                for (final String ss : r.renderAdditions) {
                    render.add(ss);
                }
            }
        }
        else if (flavour != null && !flavour.isEmpty() && ItemRevolver.specialRevolversByTag.containsKey(flavour)) {
            final SpecialRevolver r = ItemRevolver.specialRevolversByTag.get(flavour);
            if (r != null && r.renderAdditions != null) {
                for (final String ss : r.renderAdditions) {
                    render.add(ss);
                }
            }
        }
        final NBTTagCompound upgrades = this.getUpgrades(stack);
        if (upgrades.func_74762_e("bullets") > 0 && !render.contains("dev_mag")) {
            render.add("player_mag");
        }
        if (upgrades.func_74769_h("melee") > 0.0 && !render.contains("dev_bayonet")) {
            render.add("bayonet_attachment");
            render.add("player_bayonet");
        }
        if (upgrades.func_74767_n("electro")) {
            render.add("player_electro_0");
            render.add("player_electro_1");
        }
        return render.contains(group);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Matrix4 handlePerspective(ItemStack stack, final ItemCameraTransforms.TransformType cameraTransformType, final Matrix4 perspective, @Nullable final EntityLivingBase entity) {
        if (entity instanceof EntityPlayer && (cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND || cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND)) {
            final boolean main = (cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND) == (entity.func_184591_cq() == EnumHandSide.RIGHT);
            final boolean left = cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND;
            if (this.getUpgrades(stack).func_74767_n("fancyAnimation") && main) {
                final float f = ((EntityPlayer)entity).func_184825_o(ClientUtils.mc().field_71428_T.field_194147_b);
                if (f < 1.0f) {
                    float angle = 3.14159f + f * -9.42477f;
                    if (left) {
                        angle *= -1.0f;
                    }
                    if (cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || cameraTransformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND) {
                        perspective.translate(0.0, 2.0f - f, 0.0);
                    }
                    perspective.rotate(angle, 0.0, 0.0, 1.0);
                }
            }
            stack = (main ? entity.func_184614_ca() : entity.func_184592_cb());
            if (ItemNBTHelper.hasKey(stack, "reload")) {
                final float f = 3.0f - ItemNBTHelper.getInt(stack, "reload") / 20.0f;
                if (f > 0.35 && f < 1.95) {
                    if (f < 0.5) {
                        perspective.translate((0.35 - f) * 2.0, 0.0, 0.0).rotate(2.64 * (f - 0.35), 0.0, 0.0, left ? -1.0 : 1.0);
                    }
                    else if (f < 0.6) {
                        perspective.translate((f - 0.5) * 6.0, (0.5 - f) * 1.0, 0.0).rotate(0.87266, 0.0, 0.0, left ? -1.0 : 1.0);
                    }
                    else if (f < 1.7) {
                        perspective.translate(0.0, -0.6, 0.0).rotate(0.87266, 0.0, 0.0, left ? -1.0 : 1.0);
                    }
                    else if (f < 1.8) {
                        perspective.translate((1.8 - f) * 6.0, (f - 1.8) * 1.0, 0.0).rotate(0.87266, 0.0, 0.0, left ? -1.0 : 1.0);
                    }
                    else {
                        perspective.translate((f - 1.95f) * 2.0f, 0.0, 0.0).rotate(2.64 * (1.95 - f), 0.0, 0.0, left ? -1.0 : 1.0);
                    }
                }
            }
            else if (((EntityPlayer)entity).field_71070_bA instanceof ContainerRevolver) {
                perspective.translate(left ? 0.4 : -0.4, 0.4, 0.0).rotate(0.87266, 0.0, 0.0, left ? -1.0 : 1.0);
            }
        }
        return perspective;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String[][] getSpecialGroups(final ItemStack stack, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity) {
        return ItemRevolver.groups;
    }
    
    @Nonnull
    @Override
    public Matrix4 getTransformForGroups(ItemStack stack, final String[] groups, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity, final Matrix4 mat, final float partialTicks) {
        if (entity instanceof EntityPlayer && (transform == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || transform == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || transform == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND || transform == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND)) {
            final boolean main = (transform == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || transform == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND) == (entity.func_184591_cq() == EnumHandSide.RIGHT);
            final boolean left = transform == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || transform == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND;
            stack = (main ? entity.func_184614_ca() : entity.func_184592_cb());
            if (ItemNBTHelper.hasKey(stack, "reload")) {
                final float f = 3.0f - ItemNBTHelper.getInt(stack, "reload") / 20.0f;
                if ("frame".equals(groups[0])) {
                    if (f < 0.35 || f > 1.95) {
                        return ItemRevolver.matClose;
                    }
                    if (f < 0.5) {
                        return mat.setIdentity().translate(-0.625, 0.25, 0.0).rotate(-2.64 * (f - 0.35), 0.0, 0.0, 1.0);
                    }
                    if (f < 1.8) {
                        return ItemRevolver.matOpen;
                    }
                    return mat.setIdentity().translate(-0.625, 0.25, 0.0).rotate(-2.64 * (1.95 - f), 0.0, 0.0, 1.0);
                }
                else if (f > 2.5 && f < 2.9) {
                    return mat.setIdentity().translate(0.0, 0.6875, 0.0).rotate(-15.70795 * (f - 2.5), left ? -1.0 : 1.0, 0.0, 0.0);
                }
            }
            else if ("frame".equals(groups[0]) && ((EntityPlayer)entity).field_71070_bA instanceof ContainerRevolver) {
                return ItemRevolver.matOpen;
            }
        }
        return "frame".equals(groups[0]) ? ItemRevolver.matClose : ItemRevolver.matCylinder;
    }
    
    static {
        ItemRevolver.speedModUUID = Utils.generateNewUUID();
        ItemRevolver.luckModUUID = Utils.generateNewUUID();
        groups = new String[][] { { "frame" }, { "cylinder" } };
        matOpen = new Matrix4().translate(-0.625, 0.25, 0.0).rotate(-0.87266, 0.0, 0.0, 1.0);
        matClose = new Matrix4().translate(-0.625, 0.25, 0.0);
        matCylinder = new Matrix4().translate(0.0, 0.6875, 0.0);
        specialRevolvers = ArrayListMultimap.create();
        specialRevolversByTag = new HashMap<String, SpecialRevolver>();
    }
    
    public static class SpecialRevolver
    {
        public final String[] uuid;
        public final String tag;
        public final String flavour;
        public final HashMap<String, Object> baseUpgrades;
        public final String[] renderAdditions;
        
        public SpecialRevolver(final String[] uuid, final String tag, final String flavour, final HashMap<String, Object> baseUpgrades, final String[] renderAdditions) {
            this.uuid = uuid;
            this.tag = tag;
            this.flavour = flavour;
            this.baseUpgrades = baseUpgrades;
            this.renderAdditions = renderAdditions;
        }
    }
    
    @ParametersAreNonnullByDefault
    public enum RevolverPerk
    {
        COOLDOWN(f -> f > 1.0, f -> Utils.NUMBERFORMAT_PREFIXED.format((1.0 - f) * 100.0), (l, r) -> l * r, 1.0, -0.75, -0.05), 
        NOISE(f -> f > 1.0, f -> Utils.NUMBERFORMAT_PREFIXED.format((f - 1.0) * 100.0), (l, r) -> l * r, 1.0, -0.9, -0.1), 
        LUCK(f -> f < 0.0, f -> Utils.NUMBERFORMAT_PREFIXED.format(f * 100.0), (l, r) -> l + r, 0.0, 3.0, 0.5);
        
        private final DoublePredicate isBadValue;
        private final Function<Double, String> valueFormatter;
        private final DoubleBinaryOperator valueConcat;
        private final double generate_median;
        private final double generate_deviation;
        private final double generate_luckScale;
        
        private RevolverPerk(final DoublePredicate isBadValue, final Function<Double, String> valueFormatter, final DoubleBinaryOperator valueConcat, final double generate_median, final double generate_deviation, final double generate_luckScale) {
            this.isBadValue = isBadValue;
            this.valueFormatter = valueFormatter;
            this.valueConcat = valueConcat;
            this.generate_median = generate_median;
            this.generate_deviation = generate_deviation;
            this.generate_luckScale = generate_luckScale;
        }
        
        public String getNBTKey() {
            return this.name().toLowerCase();
        }
        
        @SideOnly(Side.CLIENT)
        public String getDisplayString(final double value) {
            final String key = "desc.immersiveengineering.info.revolver.perk." + this.toString();
            return (this.isBadValue.test(value) ? ChatFormatting.RED : ChatFormatting.BLUE) + I18n.func_135052_a(key, new Object[] { this.valueFormatter.apply(value) });
        }
        
        public static String getFormattedName(String name, final NBTTagCompound perksTag) {
            double averageTier = 0.0;
            for (final String key : perksTag.func_150296_c()) {
                final RevolverPerk perk = get(key);
                final double value = perksTag.func_74769_h(key);
                final double dTier = (value - perk.generate_median) / perk.generate_deviation * 3.0;
                averageTier += dTier;
                final int iTier = (int)MathHelper.func_151237_a((dTier < 0.0) ? Math.floor(dTier) : Math.ceil(dTier), -3.0, 3.0);
                final String translate = "desc.immersiveengineering.info.revolver.perk." + perk.name().toLowerCase() + ".tier" + iTier;
                name = net.minecraft.util.text.translation.I18n.func_74837_a(translate, new Object[] { name });
            }
            final int rarityTier = (int)Math.ceil(MathHelper.func_151237_a(averageTier + 3.0, 0.0, 6.0) / 6.0 * 5.0);
            final EnumRarity rarity = (rarityTier == 5) ? Lib.RARITY_Masterwork : ((rarityTier == 4) ? EnumRarity.EPIC : ((rarityTier == 3) ? EnumRarity.RARE : ((rarityTier == 2) ? EnumRarity.UNCOMMON : EnumRarity.COMMON)));
            return rarity.field_77937_e + name;
        }
        
        public static int calculateTier(final NBTTagCompound perksTag) {
            double averageTier = 0.0;
            for (final String key : perksTag.func_150296_c()) {
                final RevolverPerk perk = get(key);
                final double value = perksTag.func_74769_h(key);
                final double dTier = (value - perk.generate_median) / perk.generate_deviation * 3.0;
                averageTier += dTier;
            }
            return (int)Math.ceil(MathHelper.func_151237_a(averageTier + 3.0, 0.0, 6.0) / 6.0 * 5.0);
        }
        
        public double concat(final double left, final double right) {
            return this.valueConcat.applyAsDouble(left, right);
        }
        
        public double generateValue(final Random rand, final boolean isBad, final float luck) {
            double d = Utils.generateLuckInfluencedDouble(this.generate_median, this.generate_deviation, luck, rand, isBad, this.generate_luckScale);
            final int i = (int)(d * 100.0);
            d = i / 100.0;
            return d;
        }
        
        @Override
        public String toString() {
            return this.name().toLowerCase();
        }
        
        public static RevolverPerk get(final String name) {
            try {
                return valueOf(name.toUpperCase());
            }
            catch (final Exception e) {
                return null;
            }
        }
        
        public static RevolverPerk getRandom(final Random rand) {
            final int i = rand.nextInt(values().length);
            return values()[i];
        }
        
        public static NBTTagCompound generatePerkSet(final Random rand, final float luck) {
            final RevolverPerk goodPerk = getRandom(rand);
            final RevolverPerk badPerk = RevolverPerk.LUCK;
            double val = goodPerk.generateValue(rand, false, luck);
            final NBTTagCompound perkCompound = new NBTTagCompound();
            if (goodPerk == badPerk) {
                val = (val + badPerk.generateValue(rand, true, luck)) / 2.0;
            }
            else {
                perkCompound.func_74780_a(badPerk.getNBTKey(), badPerk.generateValue(rand, true, luck));
            }
            perkCompound.func_74780_a(goodPerk.getNBTKey(), val);
            return perkCompound;
        }
    }
}
