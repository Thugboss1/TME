// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.entity.player.InventoryPlayer;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import java.util.HashMap;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.AnvilUpdateEvent;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import net.minecraftforge.client.event.RenderPlayerEvent;
import com.rwtema.extrautils2.utils.MCTimer;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.util.List;
import net.minecraft.client.gui.GuiWinGame;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import gnu.trove.set.hash.THashSet;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.EnumMap;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import com.rwtema.extrautils2.backend.model.Textures;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.ai.attributes.BaseAttribute;
import net.minecraft.item.Item;
import java.util.UUID;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.item.ItemSword;

public class ItemLawSword extends ItemSword implements IXUItem
{
    public static final UUID soulDamageUUID;
    public static final UUID myModifier;
    public static final Item.ToolMaterial material;
    public static BaseAttribute godSlayingDamage;
    public static BaseAttribute armorPiercingDamage;
    public static BaseAttribute soulDamage;
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite sprite;
    private BoxModel sword;
    
    public ItemLawSword() {
        super(ItemLawSword.material);
        final EventHandlerSword handler = new EventHandlerSword(this);
        MinecraftForge.EVENT_BUS.register((Object)handler);
        MinecraftForge.EVENT_BUS.register((Object)new OPAnvilHandler((Item)this));
        this.func_77625_d(1);
        this.func_77656_e(0);
    }
    
    @Nonnull
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)ItemLawSword.armorPiercingDamage.func_111108_a(), (Object)new AttributeModifier(Item.field_111210_e, "Weapon modifier", 3.0, 0));
            multimap.put((Object)ItemLawSword.godSlayingDamage.func_111108_a(), (Object)new AttributeModifier(Item.field_111210_e, "Weapon modifier", 2.0, 0));
            multimap.put((Object)ItemLawSword.soulDamage.func_111108_a(), (Object)new AttributeModifier(ItemLawSword.myModifier, "Weapon modifier", 0.2564102564102564, 0));
        }
        return multimap;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, @Nonnull final EntityLivingBase attacker) {
        if (target == null || !target.func_70075_an()) {
            return false;
        }
        if (attacker.field_70170_p.field_72995_K) {
            return false;
        }
        if (!(attacker instanceof EntityPlayer)) {
            return false;
        }
        final double[] m = { target.field_70159_w, target.field_70181_x, target.field_70179_y };
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)stack.func_111283_C(EntityEquipmentSlot.MAINHAND);
        boolean flag = !target.func_180431_b(DamageSource.field_82728_o);
        if (target instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)target;
            if (player.field_71075_bZ.field_75098_d) {
                flag = false;
            }
            if (!PlayerHelper.isPlayerReal(player)) {
                flag = false;
            }
        }
        if (flag) {
            this.drainHealth(target);
        }
        this.attack(stack, target, multimap, ItemLawSword.godSlayingDamage, (DamageSource)new DamageSourceDivine((Entity)attacker, true), attacker);
        this.attack(stack, target, multimap, ItemLawSword.armorPiercingDamage, (DamageSource)new DamageSourceArmorBypass((Entity)attacker), attacker);
        target.field_70159_w = m[0];
        target.field_70181_x = m[1];
        target.field_70179_y = m[2];
        target.field_70133_I = true;
        return false;
    }
    
    private void drainHealth(final EntityLivingBase target) {
        double l = 0.0;
        final IAttributeInstance a = target.func_110140_aT().func_111152_a(SharedMonsterAttributes.field_111267_a.func_111108_a());
        final AttributeModifier attr = a.func_111127_a(ItemLawSword.soulDamageUUID);
        if (attr != null) {
            l = attr.func_111164_d();
            if (l == -1.0) {
                return;
            }
        }
        l -= 0.025641025975346565;
        if (l < -1.0) {
            l = -1.0;
        }
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        multimap.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(ItemLawSword.soulDamageUUID, "Soul Damage", l, 2));
        target.func_110140_aT().func_111147_b((Multimap)multimap);
        if (l <= -1.0) {
            target.func_70097_a(DamageSource.field_76380_i, Float.MAX_VALUE);
        }
    }
    
    public void attack(final ItemStack stack, final EntityLivingBase target, final Multimap<String, AttributeModifier> multimap, final BaseAttribute attribute, final DamageSource source, final EntityLivingBase attacker) {
        float amount = this.getAmount(stack, target, multimap, attribute);
        if (amount > 0.0f) {
            amount *= ((EntityPlayer)attacker).func_184825_o(0.0f);
            target.field_70172_ad = 0;
            target.func_70097_a(source, amount);
        }
    }
    
    public float getAmount(final ItemStack stack, final EntityLivingBase target, final Multimap<String, AttributeModifier> multimap, final BaseAttribute attribute) {
        float amount = 0.0f;
        final Collection<AttributeModifier> gsd = multimap.get((Object)attribute.func_111108_a());
        if (gsd != null) {
            for (final AttributeModifier t : gsd) {
                float d0 = (float)t.func_111164_d();
                if (t.func_111167_a() == Item.field_111210_e) {
                    d0 += EnchantmentHelper.func_152377_a(stack, target.func_70668_bt());
                }
                amount += d0;
            }
        }
        return amount;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerTextures() {
        Textures.register("rwtema_blade");
    }
    
    public void clearCaches() {
        this.sword = null;
        this.sprite = null;
    }
    
    public boolean allowOverride() {
        return false;
    }
    
    public int getMaxMetadata() {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void postTextureRegister() {
        this.sprite = (TextureAtlasSprite)Textures.sprites.get((Object)"rwtema_blade");
    }
    
    public boolean renderAsTool() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseTexture() {
        return this.sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        if (this.sword == null) {
            final float sc = 0.5f;
            final float[] handleUV = { 0.0f, 0.0f, 5.0f * sc, 16.0f * sc };
            final float[] handleBottomUV = { 9.0f * sc, 21.0f * sc, 14.0f * sc, 26.0f * sc };
            final float[] fuzzTopUV = { 5.0f * sc, 0.0f, 18.0f * sc, 13.0f * sc };
            final float[] fuzzSideUV = { 5.0f * sc, 13.0f * sc, 18.0f * sc, 17.0f * sc };
            final float[] fuzzBottomUV = { 5.0f * sc, 17.0f * sc, 18.0f * sc, 30.0f * sc };
            final float[] swordUV1 = { 0.0f * sc, 16.0f * sc, 4.0f * sc, 32.0f * sc };
            final float[] swordUV2 = { 18.0f * sc, 0.0f * sc, 22.0f * sc, 32.0f * sc };
            final float[] swordUV3 = { 24.0f * sc, 0.0f * sc, 28.0f * sc, 16.0f * sc };
            final float r = 0.029761905f;
            final float dy = -0.25f;
            final BoxModel sword = new BoxModel();
            final float s = 0.001953125f;
            sword.add(new Box(0.5f - 2.5f * r, dy, 0.5f - 2.5f * r, 0.5f + 2.5f * r, dy + 16.0f * r, 0.5f + 2.5f * r).setTexture("rwtema_blade").setTextureBounds(new float[][] { handleBottomUV, handleBottomUV, handleUV, handleUV, handleUV, handleUV }).setInvisible(2));
            sword.add(new Box(0.5f - 6.5f * r, dy + 16.0f * r, 0.5f - 6.5f * r, 0.5f + 6.5f * r, dy + 20.0f * r, 0.5f + 6.5f * r).setTexture("rwtema_blade").setTextureBounds(new float[][] { fuzzBottomUV, fuzzTopUV, fuzzSideUV, fuzzSideUV, fuzzSideUV, fuzzSideUV }));
            sword.add(new Box(0.5f - s, dy + 20.0f * r, 0.5f - 2.0f * r, 0.5f + s, dy + 36.0f * r, 0.5f + 2.0f * r).setTexture("rwtema_blade").setTextureBounds(new float[][] { null, null, swordUV1, swordUV1, swordUV1, swordUV1 }).setInvisible(15).setFlipU(4));
            sword.add(new Box(0.5f - s, dy + 36.0f * r, 0.5f - 2.0f * r, 0.5f + s, dy + 68.0f * r, 0.5f + 2.0f * r).setTexture("rwtema_blade").setTextureBounds(new float[][] { null, null, swordUV2, swordUV2, swordUV2, swordUV2 }).setInvisible(15).setFlipU(4));
            sword.add(new Box(0.5f - s, dy + 68.0f * r, 0.5f - 2.0f * r, 0.5f + s, dy + 84.0f * r, 0.5f + 2.0f * r).setTexture("rwtema_blade").setTextureBounds(new float[][] { null, null, swordUV3, swordUV3, swordUV3, swordUV3 }).setInvisible(15).setFlipU(4));
            this.sword = sword;
        }
        model.clear();
        model.isGui3D = true;
        model.tex = this.sprite;
        model.addBoxModel(this.sword);
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel createModel(final int metadata) {
        final EnumMap<ItemCameraTransforms.TransformType, Matrix4f> enumMap = new EnumMap<ItemCameraTransforms.TransformType, Matrix4f>(Transforms.blockTransforms);
        for (final ItemCameraTransforms.TransformType type : ItemCameraTransforms.TransformType.values()) {
            final Matrix4f matrix4f = Transforms.itemTransforms.get(type);
            if (matrix4f != null) {
                enumMap.put(type, matrix4f);
            }
        }
        return (IBakedModel)new PassthruModelItem(this, enumMap);
    }
    
    public void func_77663_a(final ItemStack itemstack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (world.field_72995_K) {
            return;
        }
        if (!(entity instanceof EntityPlayerMP)) {
            return;
        }
        final NBTTagCompound nbt = NBTHelper.getPersistantNBT(entity);
        nbt.func_74774_a("XU|Sword", (byte)20);
        final EntityPlayerMP entityPlayerMP = (EntityPlayerMP)entity;
        EventHandlerSword.addPlayer((EntityPlayer)entityPlayerMP, !nbt.func_74764_b("XU|SwordDim") || nbt.func_74762_e("XU|SwordDim") != world.field_73011_w.getDimension());
        nbt.func_74768_a("XU|SwordDim", world.field_73011_w.getDimension());
    }
    
    public boolean func_77616_k(@Nonnull final ItemStack stack) {
        return true;
    }
    
    static {
        soulDamageUUID = UUID.fromString("2CCDC290-A885-473A-973F-CDC5C918773B");
        myModifier = UUID.fromString("3D0B4C2D-58EA-439E-83E0-26CFC61D1124");
        material = EnumHelper.addToolMaterial("Ti-Tema-ian", 6, 2048, 10.0f, 10.0f, 22);
        ItemLawSword.godSlayingDamage = (BaseAttribute)new RangedAttribute((IAttribute)null, "extrautils2.armorpiercingattackdamage", 0.0, 0.0, Double.MAX_VALUE);
        ItemLawSword.armorPiercingDamage = (BaseAttribute)new RangedAttribute((IAttribute)null, "extrautils2.godslayingattackdamage", 0.0, 0.0, Double.MAX_VALUE);
        ItemLawSword.soulDamage = (BaseAttribute)new RangedAttribute((IAttribute)null, "extrautils2.souldamage", 0.0, 0.0, Double.MAX_VALUE);
    }
    
    public static class DamageSourceArmorBypass extends EntityDamageSource
    {
        public DamageSourceArmorBypass(final Entity entity) {
            super("player", entity);
            this.func_76348_h();
            this.func_151518_m();
        }
    }
    
    public static class DamageSourceDivine extends EntityDamageSource
    {
        public DamageSourceDivine(final Entity entity, final boolean creative) {
            super("player", entity);
            this.func_76348_h();
            this.func_151518_m();
            this.func_76359_i();
        }
    }
    
    public static class EventHandlerSword
    {
        public static THashSet<String> serverLawSwords;
        public static THashSet<String> clientLawSwords;
        private final ItemLawSword itemLawSword;
        
        public EventHandlerSword(final ItemLawSword itemLawSword) {
            this.itemLawSword = itemLawSword;
        }
        
        public static void addPlayer(final EntityPlayer player, final boolean b) {
            final String name = player.func_146103_bH().getName();
            if (!EventHandlerSword.serverLawSwords.contains((Object)name) || b) {
                EventHandlerSword.serverLawSwords.add((Object)name);
                NetworkHandler.sendToAllPlayers(new PacketLawSwordNotifier(name, true));
            }
        }
        
        public static void removePlayer(final EntityPlayer player) {
            final String name = player.func_146103_bH().getName();
            if (EventHandlerSword.serverLawSwords.contains((Object)name)) {
                EventHandlerSword.serverLawSwords.remove((Object)name);
                NetworkHandler.sendToAllPlayers(new PacketLawSwordNotifier(name, false));
            }
        }
        
        @SubscribeEvent
        public void playerLogin(final PlayerEvent.PlayerLoggedInEvent event) {
            for (final String name : FMLCommonHandler.instance().getMinecraftServerInstance().func_71213_z()) {
                NetworkHandler.sendPacketToPlayer(new PacketLawSwordNotifier(name, EventHandlerSword.serverLawSwords.contains((Object)name)), event.player);
            }
        }
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public void onRun(final GuiScreenEvent.InitGuiEvent.Post event) {
            final GuiScreen gui = event.getGui();
            if (gui instanceof GuiWinGame) {
                try {
                    final List<String> lines = (List<String>)ObfuscationReflectionHelper.getPrivateValue((Class)GuiWinGame.class, (Object)gui, new String[] { "field_146582_i", "lines" });
                    final char[] test = "IlikebigbuttsandIcannotliethismessagevandelisedbyRWTema".toCharArray();
                    int char_index = 0;
                Label_0299:
                    for (int line_index = 0; line_index < lines.size(); ++line_index) {
                        final String line = lines.get(line_index);
                        final char v = test[char_index];
                        final char[] array = { Character.toLowerCase(v), Character.toUpperCase(v) };
                        final int length = array.length;
                        int j = 0;
                        while (j < length) {
                            final char c = array[j];
                            final int k = line.indexOf(c);
                            if (k >= 0) {
                                StringBuilder formatting = new StringBuilder(ChatFormatting.RESET.toString());
                                for (int i2 = 0; i2 < k; ++i2) {
                                    if (line.charAt(i2) == '§') {
                                        formatting = formatting.append('§').append(line.charAt(i2 + 1));
                                    }
                                }
                                lines.set(line_index, line.replaceFirst(String.valueOf(c), ChatFormatting.RESET.toString() + ChatFormatting.WHITE.toString() + "" + c + "" + (Object)formatting));
                                if (++char_index >= test.length) {
                                    break Label_0299;
                                }
                                break;
                            }
                            else {
                                ++j;
                            }
                        }
                    }
                }
                catch (final ReflectionHelper.UnableToFindFieldException ex) {}
            }
        }
        
        @SubscribeEvent
        public void entTick(final LivingEvent.LivingUpdateEvent event) {
            if (event.getEntity().field_70170_p.field_72995_K) {
                return;
            }
            if (MCTimer.serverTimer % 200 == 0) {
                final IAttributeInstance a = event.getEntityLiving().func_110140_aT().func_111152_a(SharedMonsterAttributes.field_111267_a.func_111108_a());
                final AttributeModifier attr = a.func_111127_a(ItemLawSword.soulDamageUUID);
                if (attr != null) {
                    double l = attr.func_111164_d();
                    l = (Math.round(l * 39.0) + 1.0) / 39.0;
                    a.func_111124_b(attr);
                    if (l < 0.0) {
                        a.func_111121_a(new AttributeModifier(ItemLawSword.soulDamageUUID, "Soul Damage", l, 2));
                    }
                }
            }
            final Entity entity = event.getEntity();
            if (!(entity instanceof EntityPlayer) || !NBTHelper.hasPersistantNBT(entity)) {
                return;
            }
            final NBTTagCompound tagCompound = NBTHelper.getPersistantNBT(entity);
            if (!tagCompound.func_150297_b("XU|Sword", 1)) {
                return;
            }
            byte t = tagCompound.func_74771_c("XU|Sword");
            --t;
            if (t == 0) {
                tagCompound.func_82580_o("XU|Sword");
                if (entity instanceof EntityPlayerMP) {
                    final EntityPlayerMP entityPlayer = (EntityPlayerMP)entity;
                    removePlayer((EntityPlayer)entityPlayer);
                }
            }
            else {
                tagCompound.func_74774_a("XU|Sword", t);
            }
        }
        
        public void renderPlayer(final RenderPlayerEvent.Pre event) {
        }
        
        static {
            EventHandlerSword.serverLawSwords = (THashSet<String>)new THashSet(5, 0.5f);
            EventHandlerSword.clientLawSwords = (THashSet<String>)new THashSet(5, 0.5f);
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketLawSwordNotifier extends XUPacketServerToClient
    {
        String username;
        boolean swordPresent;
        
        public PacketLawSwordNotifier() {
        }
        
        public PacketLawSwordNotifier(final String player, final boolean swordPresent) {
            this.username = player;
            this.swordPresent = swordPresent;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeString(this.username);
            this.data.writeBoolean(this.swordPresent);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.username = this.readString();
            this.swordPresent = this.data.readBoolean();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return new Runnable() {
                @Override
                public void run() {
                    if (PacketLawSwordNotifier.this.swordPresent) {
                        EventHandlerSword.clientLawSwords.add((Object)PacketLawSwordNotifier.this.username);
                    }
                    else {
                        EventHandlerSword.clientLawSwords.remove((Object)PacketLawSwordNotifier.this.username);
                    }
                }
            };
        }
    }
    
    public static class OPAnvilHandler
    {
        @Nonnull
        private final Item item;
        
        public OPAnvilHandler(@Nonnull final Item item) {
            this.item = item;
        }
        
        @SubscribeEvent
        public void anvil(final AnvilUpdateEvent event) {
            final ItemStack left = event.getLeft();
            final ItemStack right = event.getRight();
            if (StackHelper.isNull(left) || left.func_77973_b() != this.item || StackHelper.isNull(right)) {
                return;
            }
            final Map<Enchantment, Integer> map1 = EnchantmentHelper.func_82781_a(left);
            final Map<Enchantment, Integer> map2 = EnchantmentHelper.func_82781_a(right);
            if (map2.isEmpty()) {
                return;
            }
            final Map<Enchantment, Integer> map3 = new HashMap<Enchantment, Integer>(map1);
            int cost = 0;
            for (final Map.Entry<Enchantment, Integer> entry : map2.entrySet()) {
                final Enchantment enchantment = entry.getKey();
                if (enchantment == null) {
                    continue;
                }
                final Integer curValue = map1.get(entry.getKey());
                final Integer addValue = entry.getValue();
                if (curValue == null) {
                    cost += addValue;
                    map3.put(entry.getKey(), addValue);
                }
                else {
                    final int value = Math.min(curValue + addValue, enchantment.func_77325_b() * 2);
                    cost += value - curValue;
                    map3.put(entry.getKey(), value);
                }
            }
            event.setCost(cost * 2);
            final ItemStack copy = left.func_77946_l();
            EnchantmentHelper.func_82782_a((Map)map3, copy);
            event.setOutput(copy);
        }
        
        @SubscribeEvent
        public void playerLogin(final PlayerEvent.PlayerRespawnEvent event) {
            this.cheatsyTema(event.player);
        }
        
        @SubscribeEvent
        public void playerLogin(final PlayerEvent.PlayerLoggedInEvent event) {
            this.cheatsyTema(event.player);
        }
        
        private void cheatsyTema(final EntityPlayer player) {
            if (PlayerHelper.isThisPlayerACheatyBastardOfCheatBastardness(player)) {
                final InventoryPlayer inventory = player.field_71071_by;
                int j = -1;
                for (int i = 0; i < inventory.func_70302_i_(); ++i) {
                    final ItemStack stack = inventory.func_70301_a(i);
                    if (StackHelper.isNull(stack)) {
                        if (j == -1) {
                            j = i;
                        }
                    }
                    else if (stack.func_77973_b() == this.item) {
                        return;
                    }
                }
                if (j != -1) {
                    inventory.func_70299_a(j, new ItemStack(this.item));
                }
            }
        }
    }
}
