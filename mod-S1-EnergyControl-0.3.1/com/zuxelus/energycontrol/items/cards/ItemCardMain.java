// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import java.util.HashMap;
import com.zuxelus.energycontrol.ServerTickHandler;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Set;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.client.renderer.texture.TextureManager;
import com.zuxelus.energycontrol.api.PanelSetting;
import java.util.Collections;
import com.zuxelus.energycontrol.api.PanelString;
import java.util.Optional;
import com.zuxelus.energycontrol.EnergyControlConfig;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import com.zuxelus.energycontrol.api.CardState;
import com.zuxelus.energycontrol.api.ICardReader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.function.Supplier;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import java.util.Map;
import com.zuxelus.energycontrol.api.IHasBars;
import com.zuxelus.energycontrol.api.ITouchAction;
import com.zuxelus.energycontrol.api.IItemCard;
import net.minecraft.item.Item;

public final class ItemCardMain extends Item implements IItemCard, ITouchAction, IHasBars
{
    private static final Map<Integer, ItemCardBase> CARDS;
    public static final int LOCATION_RANGE = 8;
    
    public ItemCardMain() {
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.canRepair = false;
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public static boolean isCard(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof IItemCard;
    }
    
    public void registerCards() {
        register((Supplier<ItemCardBase>)ItemCardEnergy::new);
        register((Supplier<ItemCardBase>)ItemCardCounter::new);
        register((Supplier<ItemCardBase>)ItemCardLiquid::new);
        register((Supplier<ItemCardBase>)ItemCardLiquidAdvanced::new);
        register((Supplier<ItemCardBase>)ItemCardText::new);
        register((Supplier<ItemCardBase>)ItemCardTime::new);
        register((Supplier<ItemCardBase>)ItemCardEnergyArray::new);
        register((Supplier<ItemCardBase>)ItemCardLiquidArray::new);
        register((Supplier<ItemCardBase>)ItemCardToggle::new);
        register((Supplier<ItemCardBase>)ItemCardVanilla::new);
        register((Supplier<ItemCardBase>)ItemCardInventory::new);
        register((Supplier<ItemCardBase>)ItemCardRedstone::new);
    }
    
    public static void register(final Supplier<ItemCardBase> factory) {
        final ItemCardBase item = factory.get();
        if (checkCard(item)) {
            ItemCardMain.CARDS.put(item.getDamage(), item);
        }
    }
    
    private static boolean checkCard(final ItemCardBase item) {
        if (!ItemCardMain.CARDS.containsKey(item.getDamage())) {
            return true;
        }
        if (item.getDamage() <= 49) {
            EnergyControl.logger.warn(String.format("Card %s was not registered. ID %d is already used for standard card.", item.getUnlocalizedName(), item.getDamage()));
        }
        else {
            EnergyControl.logger.warn(String.format("Card %s was not registered. ID %d is already used for extended card.", item.getUnlocalizedName(), item.getDamage()));
        }
        return false;
    }
    
    public static boolean containsCard(final int i) {
        return ItemCardMain.CARDS.containsKey(i);
    }
    
    public String func_77667_c(final ItemStack stack) {
        final int damage = stack.func_77952_i();
        if (ItemCardMain.CARDS.containsKey(damage)) {
            return ItemCardMain.CARDS.get(damage).getUnlocalizedName();
        }
        return "";
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        for (final Map.Entry<Integer, ItemCardBase> entry : ItemCardMain.CARDS.entrySet()) {
            final Integer key = entry.getKey();
            items.add((Object)new ItemStack((Item)this, 1, (int)key));
        }
    }
    
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        final ItemCardReader reader = new ItemCardReader(stack);
        final String title = reader.getTitle();
        if (title != null && !title.isEmpty()) {
            tooltip.add(title);
        }
        switch (stack.func_77952_i()) {
            case 18:
            case 19: {
                return;
            }
            case 10:
            case 11:
            case 12: {
                tooltip.add(I18n.func_135052_a("msg.ec.cards", new Object[] { reader.getCardCount() }));
                return;
            }
            case 13: {
                tooltip.add(I18n.func_135052_a("msg.ec.touch_card", new Object[0]));
                break;
            }
        }
        final BlockPos target = reader.getTarget();
        if (target != null) {
            tooltip.add(String.format("x: %d, y: %d, z: %d", target.func_177958_n(), target.func_177956_o(), target.func_177952_p()));
        }
    }
    
    public static CardState updateCardNBT(final ItemStack stack, final World world, final BlockPos pos, final ICardReader reader, final ItemStack upgradeStack) {
        int upgradeCountRange = 0;
        if (upgradeStack != ItemStack.field_190927_a && upgradeStack.func_77973_b() instanceof ItemUpgrade && upgradeStack.func_77952_i() == 0) {
            upgradeCountRange = upgradeStack.func_190916_E();
        }
        boolean needUpdate = true;
        final int range = 8 * (int)Math.pow(2.0, Math.min(upgradeCountRange, 7));
        CardState state = CardState.INVALID_CARD;
        final IItemCard card = (IItemCard)stack.func_77973_b();
        if (!EnergyControlConfig.disableRangeCheck && card.isRemoteCard(stack)) {
            final BlockPos target = reader.getTarget();
            if (target != null) {
                final int dx = target.func_177958_n() - pos.func_177958_n();
                final int dy = target.func_177956_o() - pos.func_177956_o();
                final int dz = target.func_177952_p() - pos.func_177952_p();
                if (Math.abs(dx) > range || Math.abs(dy) > range || Math.abs(dz) > range) {
                    needUpdate = false;
                    state = CardState.OUT_OF_RANGE;
                }
            }
            else {
                needUpdate = false;
            }
        }
        if (needUpdate) {
            state = card.update(world, reader, range, pos);
        }
        reader.setState(state);
        return state;
    }
    
    private static Optional<ItemCardBase> getCardById(final int id) {
        return Optional.ofNullable(ItemCardMain.CARDS.get(id));
    }
    
    public CardState update(final World world, final ICardReader reader, final int range, final BlockPos pos) {
        return getCardById(reader.getCardType()).map(card -> card.update(world, reader, range, pos)).orElse(null);
    }
    
    public List<PanelString> getStringData(final int settings, final ICardReader reader, final boolean isServer, final boolean showLabels) {
        return getCardById(reader.getCardType()).map(card -> card.getStringData(settings, reader, isServer, showLabels)).orElseGet(Collections::emptyList);
    }
    
    public List<PanelSetting> getSettingsList(final ItemStack stack) {
        return getCardById(stack.func_77952_i()).map(card -> card.getSettingsList(stack)).orElse(null);
    }
    
    public boolean isRemoteCard(final ItemStack stack) {
        return getCardById(stack.func_77952_i()).map(card -> card.isRemoteCard(stack)).orElse(false);
    }
    
    public boolean enableTouch(final ItemStack stack) {
        return getCardById(stack.func_77952_i()).map(card -> card instanceof ITouchAction).orElse(false);
    }
    
    public boolean runTouchAction(final World world, final ICardReader reader, final ItemStack stack) {
        return getCardById(reader.getCardType()).filter(card -> card instanceof ITouchAction).map(card -> ((ITouchAction)card).runTouchAction(world, reader, stack)).orElse(false);
    }
    
    public void renderImage(final TextureManager manager, final ICardReader reader) {
        getCardById(reader.getCardType()).filter(card -> card instanceof ITouchAction).ifPresent(card -> ((ITouchAction)card).renderImage(manager, reader));
    }
    
    public boolean enableBars(final ItemStack stack) {
        return getCardById(stack.func_77952_i()).map(card -> card instanceof IHasBars).orElse(false);
    }
    
    public void renderBars(final TextureManager manager, final double displayWidth, final double displayHeight, final ICardReader reader) {
        getCardById(reader.getCardType()).filter(card -> card instanceof IHasBars).ifPresent(card -> ((IHasBars)card).renderBars(manager, displayWidth, displayHeight, reader));
    }
    
    public static void registerModels() {
        for (final Map.Entry<Integer, ItemCardBase> entry : ItemCardMain.CARDS.entrySet()) {
            final Integer key = entry.getKey();
            if (key <= 49) {
                ModItems.registerItemModel(ModItems.itemCard, key, ItemCardMain.CARDS.get(key).getName());
            }
        }
    }
    
    public static void registerExtendedModels() {
        for (final Map.Entry<Integer, ItemCardBase> entry : ItemCardMain.CARDS.entrySet()) {
            final Integer key = entry.getKey();
            if (key > 49) {
                ModItems.registerExternalItemModel(ModItems.itemCard, key, ItemCardMain.CARDS.get(key).getName());
            }
        }
    }
    
    public static Set<Integer> getCardIds() {
        return ItemCardMain.CARDS.keySet();
    }
    
    public static void sendCardToWS(final List<PanelString> list, final ICardReader reader) {
        if (EnergyControlConfig.webSocket.wsHost.isEmpty()) {
            return;
        }
        final String id = reader.getId();
        final JsonObject json = new JsonObject();
        json.addProperty("id", id);
        final JsonArray array = new JsonArray();
        for (final PanelString panelString : list) {
            final JsonObject line = new JsonObject();
            if (panelString.textLeft != null) {
                line.addProperty("left", panelString.textLeft);
                line.addProperty("left_color", (Number)panelString.colorLeft);
            }
            if (panelString.textCenter != null) {
                line.addProperty("center", panelString.textCenter);
                line.addProperty("center_color", (Number)panelString.colorCenter);
            }
            if (panelString.textRight != null) {
                line.addProperty("right", panelString.textRight);
                line.addProperty("right_color", (Number)panelString.colorRight);
            }
            array.add((JsonElement)line);
        }
        json.add("lines", (JsonElement)array);
        ServerTickHandler.instance.cards.put(id, json);
    }
    
    static {
        CARDS = new HashMap<Integer, ItemCardBase>();
    }
}
