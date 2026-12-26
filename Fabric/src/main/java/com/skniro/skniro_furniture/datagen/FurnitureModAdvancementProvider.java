package com.skniro.skniro_furniture.datagen;

import com.skniro.skniro_furniture.Furniture;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementCriterion;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class FurnitureModAdvancementProvider extends FabricAdvancementProvider {
	protected FurnitureModAdvancementProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
		super(output, registryLookup);
	}

	private static Identifier id(String name) {
		return Identifier.of(Furniture.MOD_ID, name);
	}

	private static TagKey<Item> tag(String name) {
		return TagKey.of(RegistryKeys.ITEM, id(name));
	}

	private static ItemConvertible item(RegistryEntryLookup<Item> items, String name) {
		return items.getOrThrow(RegistryKey.of(RegistryKeys.ITEM, id(name))).value();
	}

	/** Matches an inventory that contains an item of any of the given tags. */
	private static AdvancementCriterion<InventoryChangedCriterion.Conditions> hasTags(RegistryEntryLookup<Item> items, String... names) {
		ItemPredicate[] predicates = new ItemPredicate[names.length];
		for (int i = 0; i < names.length; i++) {
			predicates[i] = ItemPredicate.Builder.create().tag(tag(names[i])).build();
		}
		return InventoryChangedCriterion.Conditions.items(predicates);
	}

	/** One advancement: its id, parent id (null for the root), frame, icon item and criteria. */
	private record Spec(String name, String parent, AdvancementFrame frame, String icon, String[][] criteria) {
	}

	/**
	 * The full achievement tree. Criteria entries are {criterionName, tag...}; several tags in one
	 * entry mean "any of them". Parents must be declared before their children.
	 */
	private static final Spec[] SPECS = {
			// root
			new Spec("furnishing", null, AdvancementFrame.TASK, "acacia_plank_chair",
					new String[][]{{"get_furniture", "furniture"}}),

			// 家具入门
			new Spec("furniture_intro", "furnishing", AdvancementFrame.GOAL, "acacia_plank_chair",
					new String[][]{{"get_cushion", "cushions"}, {"get_chair", "chairs"},
							{"get_coffee_chair", "coffee_chairs"}, {"get_sofa", "sofas"}}),
			new Spec("cushion", "furniture_intro", AdvancementFrame.TASK, "acacia_black_cushion",
					new String[][]{{"get_cushion", "cushions"}}),
			new Spec("chair", "furniture_intro", AdvancementFrame.TASK, "acacia_plank_chair",
					new String[][]{{"get_chair", "chairs"}}),
			new Spec("coffee_chair", "furniture_intro", AdvancementFrame.TASK, "acacia_plank_coffee_chair_black",
					new String[][]{{"get_coffee_chair", "coffee_chairs"}}),
			new Spec("sofa", "furniture_intro", AdvancementFrame.TASK, "black_sofa",
					new String[][]{{"get_sofa", "sofas"}}),

			// 木工基础
			new Spec("carpentry_basics", "furnishing", AdvancementFrame.GOAL, "acacia_table",
					new String[][]{{"get_plank_table", "plank_tables"}, {"get_coffee_table", "coffee_tables"},
							{"get_end_table", "end_tables"}, {"get_glass_table", "glass_tables"},
							{"get_book_desk", "book_desks"}, {"get_bedside_cabinet", "bedside_cabinets"},
							{"get_desk_cabinet", "desk_cabinets"}}),
			new Spec("plank_table", "carpentry_basics", AdvancementFrame.TASK, "acacia_table",
					new String[][]{{"get_plank_table", "plank_tables"}}),
			new Spec("coffee_table", "carpentry_basics", AdvancementFrame.TASK, "acacia_plank_coffee_table",
					new String[][]{{"get_coffee_table", "coffee_tables"}}),
			new Spec("end_table", "carpentry_basics", AdvancementFrame.TASK, "acacia_end_table",
					new String[][]{{"get_end_table", "end_tables"}}),
			new Spec("glass_table", "carpentry_basics", AdvancementFrame.TASK, "acacia_plank_glass_table",
					new String[][]{{"get_glass_table", "glass_tables"}}),
			new Spec("book_desk", "carpentry_basics", AdvancementFrame.TASK, "acacia_planks_book_desk",
					new String[][]{{"get_book_desk", "book_desks"}}),
			new Spec("bedside_cabinet", "carpentry_basics", AdvancementFrame.TASK, "acacia_planks_bedside_cabinet",
					new String[][]{{"get_bedside_cabinet", "bedside_cabinets"}}),
			new Spec("desk_cabinet", "carpentry_basics", AdvancementFrame.TASK, "acacia_planks_desk_cabinet",
					new String[][]{{"get_desk_cabinet", "desk_cabinets"}}),

			// 厨房初学者
			new Spec("kitchen_beginner", "furnishing", AdvancementFrame.GOAL, "black_kitchen_counter",
					new String[][]{{"get_counter", "counters"}, {"get_counter_drawer", "counter_drawers"},
							{"get_kitchen_cabinet", "kitchen_cabinets"}, {"get_sink", "sinks"},
							{"get_oven", "ovens"}, {"get_fridge", "fridges"}}),
			new Spec("kitchen_counter", "kitchen_beginner", AdvancementFrame.TASK, "black_kitchen_counter",
					new String[][]{{"get_counter", "counters"}}),
			new Spec("kitchen_counter_drawer", "kitchen_beginner", AdvancementFrame.TASK, "black_kitchen_counter_drawer",
					new String[][]{{"get_counter_drawer", "counter_drawers"}}),
			new Spec("kitchen_cabinet", "kitchen_beginner", AdvancementFrame.TASK, "black_kitchen_cabinet",
					new String[][]{{"get_kitchen_cabinet", "kitchen_cabinets"}}),
			new Spec("sink", "kitchen_beginner", AdvancementFrame.TASK, "black_kitchen_sink",
					new String[][]{{"get_sink", "sinks"}}),
			new Spec("oven", "kitchen_beginner", AdvancementFrame.TASK, "black_oven",
					new String[][]{{"get_oven", "ovens"}}),
			new Spec("fridge", "kitchen_beginner", AdvancementFrame.TASK, "black_fridge",
					new String[][]{{"get_fridge", "fridges"}}),

			// 收纳大师
			new Spec("storage_master", "furnishing", AdvancementFrame.GOAL, "acacia_plank_triple_cabinet",
					new String[][]{{"get_triple_cabinet", "triple_cabinets"},
							{"get_glass_door_triple_cabinet", "glass_door_triple_cabinets"},
							{"get_four_grid_cabinet", "four_grid_cabinets"},
							{"get_glass_door_four_grid_cabinet", "glass_door_four_grid_cabinets"},
							{"get_wall_cabinet", "wall_cabinets"}}),
			new Spec("triple_cabinet", "storage_master", AdvancementFrame.TASK, "acacia_plank_triple_cabinet",
					new String[][]{{"get_triple_cabinet", "triple_cabinets"}}),
			new Spec("glass_door_triple_cabinet", "triple_cabinet", AdvancementFrame.TASK,
					"acacia_plank_double_glass_doors_triple_cabinet",
					new String[][]{{"get_glass_door_triple_cabinet", "glass_door_triple_cabinets"}}),
			new Spec("four_grid_cabinet", "storage_master", AdvancementFrame.TASK, "acacia_plank_four_grid_cabinet",
					new String[][]{{"get_four_grid_cabinet", "four_grid_cabinets"}}),
			new Spec("glass_door_four_grid_cabinet", "four_grid_cabinet", AdvancementFrame.TASK,
					"acacia_plank_double_glass_doors_four_grid_cabinet",
					new String[][]{{"get_glass_door_four_grid_cabinet", "glass_door_four_grid_cabinets"}}),
			new Spec("wall_cabinet", "storage_master", AdvancementFrame.TASK, "acacia_plank_wall_cabinet",
					new String[][]{{"get_wall_cabinet", "wall_cabinets"}}),

			// 卧室布置
			new Spec("bedroom_setup", "furnishing", AdvancementFrame.GOAL, "acacia_red_wood_bed",
					new String[][]{{"get_bed", "beds"}, {"get_bedside_cabinet", "bedside_cabinets"},
							{"get_curtain", "curtains"}, {"get_cushion", "cushions"}}),
			new Spec("bed", "bedroom_setup", AdvancementFrame.TASK, "acacia_red_wood_bed",
					new String[][]{{"get_bed", "beds"}}),
			new Spec("curtain", "bedroom_setup", AdvancementFrame.TASK, "black_wood_divider",
					new String[][]{{"get_curtain", "curtains"}}),

			// 窗与门
			new Spec("windows_and_doors", "furnishing", AdvancementFrame.GOAL, "acacia_plank_window",
					new String[][]{{"get_window", "windows"}, {"get_window_style2", "windows_style2"},
							{"get_paper_sliding_door", "paper_sliding_doors"},
							{"get_grid_glass_sliding_door", "grid_glass_sliding_doors"},
							{"get_glass_sliding_door", "glass_sliding_doors"}}),
			new Spec("window", "windows_and_doors", AdvancementFrame.TASK, "acacia_plank_window",
					new String[][]{{"get_window", "windows"}}),
			new Spec("window_style2", "windows_and_doors", AdvancementFrame.TASK, "acacia_plank_window_style2",
					new String[][]{{"get_window_style2", "windows_style2"}}),
			new Spec("paper_sliding_door", "windows_and_doors", AdvancementFrame.TASK, "acacia_black_paper_sliding_door",
					new String[][]{{"get_paper_sliding_door", "paper_sliding_doors"}}),
			new Spec("grid_glass_sliding_door", "windows_and_doors", AdvancementFrame.TASK,
					"acacia_black_grid_glass_sliding_door",
					new String[][]{{"get_grid_glass_sliding_door", "grid_glass_sliding_doors"}}),
			new Spec("glass_sliding_door", "windows_and_doors", AdvancementFrame.TASK, "acacia_black_glass_sliding_door",
					new String[][]{{"get_glass_sliding_door", "glass_sliding_doors"}}),

			// 客厅布置
			new Spec("living_room_setup", "furnishing", AdvancementFrame.GOAL, "black_sofa",
					new String[][]{{"get_sofa", "sofas"}, {"get_end_table", "end_tables"},
							{"get_tv_stand", "tv_stands"}, {"get_tv", "tvs"}}),
			new Spec("tv_stand", "living_room_setup", AdvancementFrame.TASK, "acacia_planks_tv_stand",
					new String[][]{{"get_tv_stand", "tv_stands"}}),
			new Spec("tv", "living_room_setup", AdvancementFrame.TASK, "acacia_planks_tv",
					new String[][]{{"get_tv", "tvs"}}),

			// 装饰艺术
			new Spec("decorative_art", "furnishing", AdvancementFrame.GOAL, "black_ceiling_lamp",
					new String[][]{{"get_plate", "plates"}, {"get_ceiling_lamp", "ceiling_lamps"},
							{"get_animal_painting", "animal_paintings"}}),
			new Spec("plate", "decorative_art", AdvancementFrame.TASK, "acacia_plank_plate",
					new String[][]{{"get_plate", "plates"}}),
			new Spec("ceiling_lamp", "decorative_art", AdvancementFrame.TASK, "black_ceiling_lamp",
					new String[][]{{"get_ceiling_lamp", "ceiling_lamps"}}),
			new Spec("animal_painting", "decorative_art", AdvancementFrame.TASK, "acacia_allay_draw",
					new String[][]{{"get_animal_painting", "animal_paintings"}}),

			// 挑战
			new Spec("furniture_collector", "furnishing", AdvancementFrame.CHALLENGE, "acacia_bookshelf",
					new String[][]{{"get_basics", "cushions", "chairs", "coffee_chairs", "sofas"},
							{"get_carpentry", "plank_tables", "coffee_tables", "end_tables", "glass_tables",
									"book_desks", "bedside_cabinets", "desk_cabinets"},
							{"get_kitchen", "counters", "counter_drawers", "kitchen_cabinets",
									"sinks", "ovens", "fridges"},
							{"get_storage", "triple_cabinets", "four_grid_cabinets",
									"glass_door_triple_cabinets", "glass_door_four_grid_cabinets",
									"wall_cabinets"},
							{"get_bedroom", "beds", "bedside_cabinets", "curtains", "cushions"},
							{"get_windows_doors", "windows", "windows_style2", "paper_sliding_doors",
									"grid_glass_sliding_doors", "glass_sliding_doors"},
							{"get_living_room", "sofas", "end_tables", "tv_stands", "tvs"},
							{"get_decorative", "plates", "ceiling_lamps", "animal_paintings"}}),
			new Spec("interior_design_master", "furnishing", AdvancementFrame.CHALLENGE, "acacia_planks_kitchen_sink",
					new String[][]{{"get_kitchen_counter", "counters"}, {"get_kitchen_cabinet", "kitchen_cabinets"},
							{"get_sink", "sinks"}, {"get_oven", "ovens"}, {"get_fridge", "fridges"},
							{"get_bed", "beds"}, {"get_bedside_cabinet", "bedside_cabinets"},
							{"get_curtain", "curtains"}, {"get_cushion", "cushions"},
							{"get_sofa", "sofas"}, {"get_end_table", "end_tables"},
							{"get_tv_stand", "tv_stands"}, {"get_tv", "tvs"}}),
			new Spec("furniture_tycoon", "furnishing", AdvancementFrame.CHALLENGE, "acacia_planks_book_desk",
					new String[][]{{"get_cushion", "cushions"}, {"get_chair", "chairs"},
							{"get_coffee_chair", "coffee_chairs"}, {"get_sofa", "sofas"},
							{"get_plank_table", "plank_tables"}, {"get_coffee_table", "coffee_tables"},
							{"get_end_table", "end_tables"}, {"get_glass_table", "glass_tables"},
							{"get_book_desk", "book_desks"}, {"get_bedside_cabinet", "bedside_cabinets"},
							{"get_desk_cabinet", "desk_cabinets"}, {"get_counter", "counters"},
							{"get_counter_drawer", "counter_drawers"},
							{"get_kitchen_cabinet", "kitchen_cabinets"}, {"get_sink", "sinks"},
							{"get_oven", "ovens"}, {"get_fridge", "fridges"},
							{"get_triple_cabinet", "triple_cabinets"},
							{"get_four_grid_cabinet", "four_grid_cabinets"},
							{"get_glass_door_triple_cabinet", "glass_door_triple_cabinets"},
							{"get_glass_door_four_grid_cabinet", "glass_door_four_grid_cabinets"},
							{"get_wall_cabinet", "wall_cabinets"}, {"get_bed", "beds"},
							{"get_curtain", "curtains"}, {"get_window", "windows"},
							{"get_window_style2", "windows_style2"},
							{"get_paper_sliding_door", "paper_sliding_doors"},
							{"get_grid_glass_sliding_door", "grid_glass_sliding_doors"},
							{"get_glass_sliding_door", "glass_sliding_doors"},
							{"get_tv_stand", "tv_stands"}, {"get_tv", "tvs"},
							{"get_plate", "plates"}, {"get_ceiling_lamp", "ceiling_lamps"},
							{"get_animal_painting", "animal_paintings"}}),
	};

	@Override
	public void generateAdvancement(RegistryWrapper.WrapperLookup wrapperLookup, Consumer<AdvancementEntry> consumer) {
		RegistryEntryLookup<Item> items = wrapperLookup.getWrapperOrThrow(RegistryKeys.ITEM);
		Map<String, AdvancementEntry> parents = new HashMap<>();

		for (Spec spec : SPECS) {
			// Only the root advancement carries a background image for the tab.
			Identifier background = spec.parent() == null ? id("block/bookshelf") : null;
			Advancement.Builder builder = Advancement.Builder.create()
					.display(
							item(items, spec.icon()),
							Text.translatable("advancements." + Furniture.MOD_ID + "." + spec.name() + ".title"),
							Text.translatable("advancements." + Furniture.MOD_ID + "." + spec.name() + ".description"),
							background,
							spec.frame(),
							true,
							true,
							false);
			if (spec.parent() != null) {
				builder.parent(parents.get(spec.parent()));
			}
			for (String[] criterion : spec.criteria()) {
				builder.criterion(criterion[0], hasTags(items, Arrays.copyOfRange(criterion, 1, criterion.length)));
			}
			parents.put(spec.name(), builder.build(consumer, Furniture.MOD_ID + ":" + spec.name()));
		}
	}
}
