// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.init;

import javax.annotation.Nullable;
import li.cil.scannable.api.API;
import li.cil.scannable.common.item.ItemScannerModuleEntity;
import li.cil.scannable.common.item.ItemScannerModuleBlockFluid;
import li.cil.scannable.common.item.ItemScannerModuleStructure;
import li.cil.scannable.common.item.ItemScannerModuleBlockConfigurable;
import li.cil.scannable.common.item.ItemScannerModuleBlockOreRare;
import li.cil.scannable.common.item.ItemScannerModuleBlockOreCommon;
import li.cil.scannable.common.item.ItemScannerModuleMonster;
import li.cil.scannable.common.item.ItemScannerModuleAnimal;
import li.cil.scannable.common.item.ItemScannerModuleRange;
import li.cil.scannable.common.item.ItemScannerModuleBlank;
import li.cil.scannable.common.item.ItemScanner;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("scannable")
public final class Items
{
    @GameRegistry.ObjectHolder("scanner")
    public static final Item scanner;
    @GameRegistry.ObjectHolder("module_blank")
    public static final Item moduleBlank;
    @GameRegistry.ObjectHolder("module_range")
    public static final Item moduleRange;
    @GameRegistry.ObjectHolder("module_animal")
    public static final Item moduleAnimal;
    @GameRegistry.ObjectHolder("module_monster")
    public static final Item moduleMonster;
    @GameRegistry.ObjectHolder("module_ore_common")
    public static final Item moduleOreCommon;
    @GameRegistry.ObjectHolder("module_ore_rare")
    public static final Item moduleOreRare;
    @GameRegistry.ObjectHolder("module_block")
    public static final Item moduleBlock;
    @GameRegistry.ObjectHolder("module_structure")
    public static final Item moduleStructure;
    @GameRegistry.ObjectHolder("module_fluid")
    public static final Item moduleFluid;
    @GameRegistry.ObjectHolder("module_entity")
    public static final Item moduleEntity;
    
    public static List<Item> getAllItems() {
        return Arrays.asList(Items.scanner, Items.moduleBlank, Items.moduleRange, Items.moduleAnimal, Items.moduleMonster, Items.moduleOreCommon, Items.moduleOreRare, Items.moduleBlock, Items.moduleStructure, Items.moduleFluid, Items.moduleEntity);
    }
    
    public static boolean isScanner(final ItemStack stack) {
        return isItem(stack, Items.scanner);
    }
    
    public static boolean isModuleRange(final ItemStack stack) {
        return isItem(stack, Items.moduleRange);
    }
    
    public static boolean isModuleAnimal(final ItemStack stack) {
        return isItem(stack, Items.moduleAnimal);
    }
    
    public static boolean isModuleMonster(final ItemStack stack) {
        return isItem(stack, Items.moduleMonster);
    }
    
    public static boolean isModuleOreCommon(final ItemStack stack) {
        return isItem(stack, Items.moduleOreCommon);
    }
    
    public static boolean isModuleOreRare(final ItemStack stack) {
        return isItem(stack, Items.moduleOreRare);
    }
    
    public static boolean isModuleBlock(final ItemStack stack) {
        return isItem(stack, Items.moduleBlock);
    }
    
    public static boolean isModuleStructure(final ItemStack stack) {
        return isItem(stack, Items.moduleStructure);
    }
    
    public static boolean isModuleFluid(final ItemStack stack) {
        return isItem(stack, Items.moduleFluid);
    }
    
    public static boolean isModuleEntity(final ItemStack stack) {
        return isItem(stack, Items.moduleEntity);
    }
    
    public static void register(final IForgeRegistry<Item> registry) {
        registerItem(registry, new ItemScanner(), "scanner");
        registerItem(registry, new ItemScannerModuleBlank(), "module_blank");
        registerItem(registry, new ItemScannerModuleRange(), "module_range");
        registerItem(registry, new ItemScannerModuleAnimal(), "module_animal");
        registerItem(registry, new ItemScannerModuleMonster(), "module_monster");
        registerItem(registry, new ItemScannerModuleBlockOreCommon(), "module_ore_common");
        registerItem(registry, new ItemScannerModuleBlockOreRare(), "module_ore_rare");
        registerItem(registry, new ItemScannerModuleBlockConfigurable(), "module_block");
        registerItem(registry, new ItemScannerModuleStructure(), "module_structure");
        registerItem(registry, new ItemScannerModuleBlockFluid(), "module_fluid");
        registerItem(registry, new ItemScannerModuleEntity(), "module_entity");
    }
    
    private static void registerItem(final IForgeRegistry<Item> registry, final Item item, final String name) {
        registry.register(item.func_77655_b("scannable." + name).func_77637_a(API.creativeTab).setRegistryName(name));
    }
    
    private static boolean isItem(final ItemStack stack, @Nullable final Item item) {
        return !stack.func_190926_b() && stack.func_77973_b() == item;
    }
    
    private Items() {
    }
    
    static {
        scanner = null;
        moduleBlank = null;
        moduleRange = null;
        moduleAnimal = null;
        moduleMonster = null;
        moduleOreCommon = null;
        moduleOreRare = null;
        moduleBlock = null;
        moduleStructure = null;
        moduleFluid = null;
        moduleEntity = null;
    }
}
