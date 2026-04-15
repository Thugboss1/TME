// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.init;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Loader;
import cofh.core.enchantment.EnchantmentVorpal;
import cofh.core.enchantment.EnchantmentSoulbound;
import cofh.core.enchantment.EnchantmentSmelting;
import cofh.core.enchantment.EnchantmentSmashing;
import cofh.core.enchantment.EnchantmentMultishot;
import cofh.core.enchantment.EnchantmentLeech;
import cofh.core.enchantment.EnchantmentInsight;
import cofh.core.enchantment.EnchantmentHolding;
import net.minecraft.enchantment.Enchantment;

public class CoreEnchantments
{
    public static final CoreEnchantments INSTANCE;
    public static boolean disableAll;
    public static boolean registered;
    public static Enchantment holding;
    public static Enchantment insight;
    public static Enchantment leech;
    public static Enchantment multishot;
    public static Enchantment smashing;
    public static Enchantment smelting;
    public static Enchantment soulbound;
    public static Enchantment vorpal;
    
    private CoreEnchantments() {
    }
    
    public static void preInit() {
        CoreEnchantments.holding = new EnchantmentHolding("cofhcore:holding");
        CoreEnchantments.insight = new EnchantmentInsight("cofhcore:insight");
        CoreEnchantments.leech = new EnchantmentLeech("cofhcore:leech");
        CoreEnchantments.multishot = new EnchantmentMultishot("cofhcore:multishot");
        CoreEnchantments.smashing = new EnchantmentSmashing("cofhcore:smashing");
        CoreEnchantments.smelting = new EnchantmentSmelting("cofhcore:smelting");
        CoreEnchantments.soulbound = new EnchantmentSoulbound("cofhcore:soulbound");
        CoreEnchantments.vorpal = new EnchantmentVorpal("cofhcore:vorpal");
    }
    
    public static void register() {
        if (CoreEnchantments.disableAll || CoreEnchantments.registered) {
            return;
        }
        final ModContainer callingContainer = Loader.instance().activeModContainer();
        final ModContainer cofhContainer = FMLCommonHandler.instance().findContainerFor((Object)"cofhcore");
        Loader.instance().setActiveModContainer(cofhContainer);
        MinecraftForge.EVENT_BUS.register((Object)CoreEnchantments.INSTANCE);
        CoreEnchantments.registered = true;
        Loader.instance().setActiveModContainer(callingContainer);
    }
    
    public static boolean registered() {
        return CoreEnchantments.registered;
    }
    
    @SubscribeEvent
    public void registerEnchantments(final RegistryEvent.Register<Enchantment> event) {
        final IForgeRegistry<Enchantment> registry = (IForgeRegistry<Enchantment>)event.getRegistry();
        registry.register((IForgeRegistryEntry)CoreEnchantments.holding);
        registry.register((IForgeRegistryEntry)CoreEnchantments.insight);
        registry.register((IForgeRegistryEntry)CoreEnchantments.leech);
        registry.register((IForgeRegistryEntry)CoreEnchantments.multishot);
        registry.register((IForgeRegistryEntry)CoreEnchantments.smashing);
        registry.register((IForgeRegistryEntry)CoreEnchantments.smelting);
        registry.register((IForgeRegistryEntry)CoreEnchantments.soulbound);
        registry.register((IForgeRegistryEntry)CoreEnchantments.vorpal);
    }
    
    public static void addEnchantment(final ItemStack stack, final Enchantment ench, final int level) {
        addEnchantment(stack.func_77978_p(), Enchantment.func_185258_b(ench), level);
    }
    
    public static void addEnchantment(final NBTTagCompound nbt, final Enchantment ench, final int level) {
        addEnchantment(nbt, Enchantment.func_185258_b(ench), level);
    }
    
    public static void addEnchantment(final ItemStack stack, final int id, final int level) {
        addEnchantment(stack.func_77978_p(), id, level);
    }
    
    public static void addEnchantment(NBTTagCompound nbt, final int id, final int level) {
        if (nbt == null) {
            nbt = new NBTTagCompound();
        }
        final NBTTagList list = getEnchantmentTagList(nbt);
        boolean found = false;
        for (int i = 0; i < list.func_74745_c() && !found; ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            if (tag.func_74765_d("id") == id) {
                tag.func_74777_a("id", (short)id);
                tag.func_74777_a("lvl", (short)level);
                found = true;
            }
        }
        if (!found) {
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74777_a("id", (short)id);
            tag2.func_74777_a("lvl", (short)level);
            list.func_74742_a((NBTBase)tag2);
        }
        nbt.func_74782_a("ench", (NBTBase)list);
    }
    
    private static NBTTagList getEnchantmentTagList(final NBTTagCompound nbt) {
        return nbt.func_150295_c("ench", 10);
    }
    
    static {
        INSTANCE = new CoreEnchantments();
        CoreEnchantments.disableAll = false;
        CoreEnchantments.registered = false;
    }
}
