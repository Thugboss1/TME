// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore;

import java.util.function.Supplier;
import java.util.HashMap;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import com.zeitheron.hammercore.utils.math.ExpressionEvaluator;
import com.zeitheron.hammercore.utils.math.functions.ExpressionFunction;
import com.zeitheron.hammercore.internal.items.ITooltipInjector;
import net.minecraft.client.resources.I18n;
import net.minecraft.block.Block;
import com.zeitheron.hammercore.internal.blocks.IWitherProofBlock;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TooltipAPI
{
    private static final ThreadLocal<Map<String, String>> results;
    private static final ThreadLocal<Map<String, String>> currentVars;
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void tooltipEvt(final ItemTooltipEvent evt) {
        try {
            final List<String> tooltip = evt.getToolTip();
            if (Block.func_149634_a(evt.getItemStack().func_77973_b()) instanceof IWitherProofBlock) {
                tooltip.add(I18n.func_135052_a("info.hammercore:witherproof", new Object[0]));
            }
            final Map<String, String> currentVars = TooltipAPI.currentVars.get();
            final Map<String, String> results = TooltipAPI.results.get();
            currentVars.clear();
            currentVars.put("count", "" + evt.getItemStack().func_190916_E());
            currentVars.put("damage", "" + evt.getItemStack().func_77952_i());
            currentVars.put("nbt", "" + evt.getItemStack().func_77978_p());
            if (evt.getItemStack().func_77973_b() instanceof ITooltipInjector) {
                ((ITooltipInjector)evt.getItemStack().func_77973_b()).injectVariables(evt.getItemStack(), currentVars);
            }
            int i = 0;
            while (true) {
                final String b = evt.getItemStack().func_77977_a() + ".tooltip" + i;
                String l = I18n.func_135052_a(b, new Object[0]);
                if (b.equals(l)) {
                    break;
                }
                for (final String var : currentVars.keySet()) {
                    l = l.replaceAll("&" + var, currentVars.get(var));
                }
                try {
                    if (l.contains("parse[") && l.substring(l.indexOf("parse[")).contains("]")) {
                        String sput = "";
                        String toEat = l;
                        int size = 0;
                        while (toEat.contains("parse[") && toEat.substring(toEat.indexOf("parse[")).contains("]")) {
                            final int parseStart = toEat.indexOf("parse[");
                            sput += toEat.substring(0, parseStart);
                            String fullExpr = toEat.substring(parseStart);
                            fullExpr = fullExpr.substring(0, fullExpr.indexOf("]") + 1);
                            final String expr = fullExpr.substring(6, fullExpr.length() - 1);
                            if (results.containsKey(expr)) {
                                sput += results.get(expr);
                            }
                            else {
                                try {
                                    final String res = ExpressionEvaluator.evaluate(expr, new ExpressionFunction[0]);
                                    sput += res;
                                    results.put(expr, res);
                                }
                                catch (final Throwable err) {
                                    l = l.replaceAll(fullExpr, "ERROR: " + expr);
                                }
                            }
                            final int s = parseStart + fullExpr.length();
                            size += s;
                            toEat = toEat.substring(s);
                        }
                        l = sput;
                    }
                }
                catch (final Throwable t) {}
                tooltip.add(l);
                ++i;
            }
        }
        catch (final Throwable t2) {}
    }
    
    static {
        results = ThreadLocal.withInitial((Supplier<? extends Map<String, String>>)HashMap::new);
        currentVars = ThreadLocal.withInitial((Supplier<? extends Map<String, String>>)HashMap::new);
    }
}
