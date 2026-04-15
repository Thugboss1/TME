// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import com.creativemd.creativecore.common.config.holder.ConfigKey;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.config.gui.GuiInfoStackButton;
import net.minecraft.init.Blocks;
import com.creativemd.creativecore.common.gui.container.GuiParent;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonElement;
import com.creativemd.creativecore.common.config.ConfigTypeConveration;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockAir;
import net.minecraft.item.ItemBlock;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.Map;
import java.security.InvalidParameterException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.item.crafting.Ingredient;

public abstract class InfoStack extends Ingredient
{
    public static HashMap<String, Class<? extends InfoStack>> types;
    public static ArrayList<InfoStackObjectParser> objectParser;
    public int stackSize;
    protected static Field displayOnCreativeTab;
    
    public static void registerObjectParser(final InfoStackObjectParser parser) {
        InfoStack.objectParser.add(parser);
    }
    
    public static void registerType(final String id, final Class<? extends InfoStack> classType) {
        if (InfoStack.types.containsKey(id)) {
            throw new IllegalArgumentException("Id '" + id + "' is already taken!");
        }
        try {
            classType.getConstructor((Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException | SecurityException e) {
            throw new InvalidParameterException("The class does not contain an empty constructor!");
        }
        InfoStack.types.put(id, classType);
    }
    
    public static String getIDFromClass(final Class<? extends InfoStack> classType) {
        for (final Map.Entry<String, Class<? extends InfoStack>> entry : InfoStack.types.entrySet()) {
            if (entry.getValue() == classType) {
                return entry.getKey();
            }
        }
        System.out.println("Could not find type for class " + classType.getName());
        return "";
    }
    
    public static InfoStack parseObject(final Object stack) {
        if (stack == null) {
            return null;
        }
        if (stack instanceof InfoStack) {
            return (InfoStack)stack;
        }
        for (int i = 0; i < InfoStack.objectParser.size(); ++i) {
            InfoStack temp = null;
            try {
                temp = InfoStack.objectParser.get(i).parseObject(stack);
            }
            catch (final Exception e) {
                temp = null;
            }
            if (temp != null) {
                return temp;
            }
        }
        return null;
    }
    
    public static InfoStack parseNBT(final NBTTagCompound nbt) {
        final String id = nbt.func_74779_i("id");
        final Class<? extends InfoStack> classType = InfoStack.types.get(id);
        if (classType == null) {
            System.out.println("Missing class type=" + id);
        }
        try {
            final InfoStack info = (InfoStack)classType.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            info.loadFromNBT(nbt);
            return info;
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public String getID() {
        return getIDFromClass(this.getClass());
    }
    
    public InfoStack(int stackSize) {
        super(0);
        this.stackSize = 0;
        if (stackSize < 0) {
            stackSize = 0;
        }
        this.stackSize = stackSize;
    }
    
    public InfoStack() {
        super(0);
        this.stackSize = 0;
    }
    
    public ItemStack[] func_193365_a() {
        return this.getAllPossibleItemStacks().toArray(new ItemStack[0]);
    }
    
    public boolean apply(@Nullable final ItemStack stack) {
        return stack != null && this.isInstance(stack);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("id", this.getID());
        nbt.func_74768_a("count", this.stackSize);
        this.writeToNBTExtra(nbt);
        return nbt;
    }
    
    protected abstract void writeToNBTExtra(final NBTTagCompound p0);
    
    public void loadFromNBT(final NBTTagCompound nbt) {
        this.stackSize = nbt.func_74762_e("count");
        this.loadFromNBTExtra(nbt);
    }
    
    protected abstract void loadFromNBTExtra(final NBTTagCompound p0);
    
    public int getAmount(final ItemStack stack) {
        if (this.stackSize == 0) {
            return Integer.MAX_VALUE;
        }
        return stack.func_190916_E() / this.stackSize;
    }
    
    public boolean isInstance(final ItemStack stack) {
        return this.isInstanceIgnoreSize(stack) && this.stackSize <= stack.func_190916_E();
    }
    
    public boolean isInstance(final InfoStack info) {
        return this.isInstanceIgnoreSize(info) && this.stackSize < info.stackSize && false;
    }
    
    public abstract boolean isInstanceIgnoreSize(final InfoStack p0);
    
    public abstract InfoStack copy();
    
    public ItemStack getItemStack() {
        return this.getItemStack(this.stackSize);
    }
    
    public abstract ArrayList<ItemStack> getAllPossibleItemStacks();
    
    public abstract ItemStack getItemStack(final int p0);
    
    protected abstract boolean isStackInstanceIgnoreSize(final ItemStack p0);
    
    public boolean isInstanceIgnoreSize(final ItemStack stack) {
        return !stack.func_190926_b() && this.isStackInstanceIgnoreSize(stack);
    }
    
    public boolean equals(final Object object) {
        return object instanceof InfoStack && ((InfoStack)object).stackSize == this.stackSize && this.equalsIgnoreSize(object);
    }
    
    public abstract boolean equalsIgnoreSize(final Object p0);
    
    protected static List<ItemStack> getAllExistingItems() {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Item item : Item.field_150901_e) {
            item.func_150895_a(item.func_77640_w(), (NonNullList)stacks);
        }
        for (final Block block : Block.field_149771_c) {
            try {
                block.func_149666_a((CreativeTabs)InfoStack.displayOnCreativeTab.get(block), (NonNullList)stacks);
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return (List<ItemStack>)stacks;
    }
    
    static {
        InfoStack.types = new HashMap<String, Class<? extends InfoStack>>();
        InfoStack.objectParser = new ArrayList<InfoStackObjectParser>();
        registerType("block", InfoBlock.class);
        registerObjectParser(new InfoStackObjectParser() {
            @Override
            public InfoStack parseObject(final Object object) {
                Block block = null;
                if (object instanceof Block) {
                    block = (Block)object;
                }
                if (object instanceof ItemBlock) {
                    block = Block.func_149634_a((Item)object);
                }
                if (block != null && !(block instanceof BlockAir)) {
                    return new InfoBlock(block);
                }
                return null;
            }
        });
        registerType("item", InfoItem.class);
        registerObjectParser(new InfoStackObjectParser() {
            @Override
            public InfoStack parseObject(final Object object) {
                if (object instanceof Item && !(object instanceof ItemBlock)) {
                    return new InfoItem((Item)object);
                }
                return null;
            }
        });
        registerType("itemstack", InfoItemStack.class);
        registerObjectParser(new InfoStackObjectParser() {
            @Override
            public InfoStack parseObject(final Object object) {
                if (!(object instanceof ItemStack)) {
                    return null;
                }
                if (((ItemStack)object).func_77960_j() != 32767) {
                    return new InfoItemStack((ItemStack)object);
                }
                if (((ItemStack)object).func_77973_b() instanceof ItemBlock) {
                    return new InfoBlock(Block.func_149634_a(((ItemStack)object).func_77973_b()));
                }
                return new InfoItem(((ItemStack)object).func_77973_b());
            }
        });
        registerType("material", InfoMaterial.class);
        registerObjectParser(new InfoStackObjectParser() {
            @Override
            public InfoStack parseObject(final Object object) {
                if (object instanceof Material) {
                    return new InfoMaterial((Material)object);
                }
                return null;
            }
        });
        registerType("ore", InfoOre.class);
        registerObjectParser(new InfoStackObjectParser() {
            @Override
            public InfoStack parseObject(final Object object) {
                if (object instanceof String) {
                    return new InfoOre((String)object);
                }
                if (object instanceof ArrayList) {
                    ArrayList<Integer> oresIDs = new ArrayList<Integer>();
                    final ArrayList ores = (ArrayList)object;
                    for (int i = 0; i < ores.size(); ++i) {
                        final ArrayList<Integer> neworesIDs = new ArrayList<Integer>();
                        final int[] oreIDsofStack = OreDictionary.getOreIDs((ItemStack)ores.get(i));
                        for (int j = 0; j < oreIDsofStack.length; ++j) {
                            if (i == 0 || oresIDs.contains(oreIDsofStack[j])) {
                                neworesIDs.add(oreIDsofStack[j]);
                            }
                        }
                        oresIDs = neworesIDs;
                    }
                    if (oresIDs.size() == 1) {
                        return new InfoOre(OreDictionary.getOreName((int)oresIDs.get(0)));
                    }
                }
                return null;
            }
        });
        registerType("name", InfoName.class);
        registerType("fuel", InfoFuel.class);
        ConfigTypeConveration.registerSpecialType(x -> InfoStack.class.isAssignableFrom(x), (ConfigTypeConveration<Object>)new ConfigTypeConveration.SimpleConfigTypeConveration<InfoStack>() {
            @Override
            public InfoStack readElement(final InfoStack defaultValue, final boolean loadDefault, final JsonElement element) {
                if (element.isJsonPrimitive() && ((JsonPrimitive)element).isString()) {
                    try {
                        return InfoStack.parseNBT(JsonToNBT.func_180713_a(element.getAsString()));
                    }
                    catch (final NBTException e) {
                        e.printStackTrace();
                    }
                }
                return defaultValue;
            }
            
            @Override
            public JsonElement writeElement(final InfoStack value, final InfoStack defaultValue, final boolean saveDefault) {
                return (JsonElement)new JsonPrimitive(value.writeToNBT(new NBTTagCompound()).toString());
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void createControls(final GuiParent parent, final Class clazz, final int recommendedWidth) {
                parent.addControl(new GuiInfoStackButton("data", 0, 0, Math.min(150, parent.width - 50), 14, new InfoBlock(Blocks.field_150346_d)));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void loadValue(final InfoStack value, final GuiParent parent) {
                final GuiInfoStackButton button = (GuiInfoStackButton)parent.get("data");
                button.set(value);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            protected InfoStack saveValue(final GuiParent parent, final Class clazz) {
                final GuiInfoStackButton button = (GuiInfoStackButton)parent.get("data");
                return button.get();
            }
            
            @Override
            public InfoStack set(final ConfigKey.ConfigKeyField key, final InfoStack value) {
                return value;
            }
        });
        InfoStack.displayOnCreativeTab = ReflectionHelper.findField((Class)Block.class, new String[] { "displayOnCreativeTab", "field_149772_a" });
    }
    
    public abstract static class InfoStackObjectParser
    {
        public abstract InfoStack parseObject(final Object p0);
    }
}
