package com.isag.rest.recipe;

import com.isag.businessservice.*;
import com.isag.dto.InvDetailDTO;
import com.isag.dto.InvItemDTO;
import com.isag.dto.SymbolDTO;
import com.isag.entity.IsagUser;

import javax.ejb.EJB;
import javax.transaction.Transactional;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Resource for Recipe/Formula Management
 */
@Path("/recipe")
public class RecipeResource {

    @EJB
    private RecipeService recipeService;

    @EJB
    private InvItemService invItemService;

    @EJB
    private SymbolService symbolService;

    @EJB
    private ItemSumitionService itemSumitionService;

    // @EJB
    // private AutoCompleteService autoCompleteService; // Service doesn't exist

    /**
     * List all items for recipes
     * GET /api/recipe/items/{branchId}
     */
    @Path("/items/{branchId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getItems(@PathParam("branchId") Integer branchId) {
        try {
            List<InvItemDTO> items = invItemService.getItemsByBranch(branchId);
            return Response.ok(items).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get items: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get recipe details by item
     * GET /api/recipe/{branchId}/{itemId}
     */
    @Path("/{branchId}/{itemId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getRecipeByItem(
            @PathParam("branchId") Integer branchId,
            @PathParam("itemId") Integer itemId) {
        try {
            List<InvDetailDTO> recipes = recipeService.getRecibeDtoListByItem(branchId, itemId);
            return Response.ok(recipes).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get recipes: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Get all symbols
     * GET /api/recipe/symbols/{companyId}
     */
    @Path("/symbols/{companyId}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSymbols(@PathParam("companyId") Integer companyId) {
        try {
            List<SymbolDTO> symbols = symbolService.getSymbolsByCompany(companyId);
            return Response.ok(symbols).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to get symbols: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Create recipe detail
     * POST /api/recipe
     */
    @Transactional
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createRecipe(RecipeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            InvDetailDTO savedRecipe = recipeService.Save(request.getRecipe(), user);
            return Response.status(Response.Status.CREATED).entity(savedRecipe).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create recipe: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update recipe detail
     * PUT /api/recipe/{id}
     */
    @Transactional
    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateRecipe(
            @PathParam("id") Integer id,
            RecipeRequest request) {
        try {
            InvDetailDTO recipe = request.getRecipe();
            recipe.setId(id);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            InvDetailDTO updatedRecipe = recipeService.Save(recipe, user);
            return Response.ok(updatedRecipe).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update recipe: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete recipe detail
     * DELETE /api/recipe
     */
    @Transactional
    @POST
    @Path("/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteRecipe(RecipeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            recipeService.delete(request.getRecipe(), user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Recipe deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete recipe: " + e.getMessage()))
                    .build();
        }
    }

    // COMMENTED OUT: AutoCompleteService doesn't exist
    /*
    @Path("/autocomplete/items")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response autocompleteItems(
            @QueryParam("query") String query,
            @QueryParam("branchId") Integer branchId) {
        try {
            List<Map<String, Object>> items = autoCompleteService.searchItems(query, branchId, null);
            return Response.ok(items).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to autocomplete items: " + e.getMessage()))
                    .build();
        }
    }
    */

    /**
     * Create item summation/aggregation
     * POST /api/recipe/itemsumition
     */
    @Transactional
    @Path("/itemsumition")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createItemSumition(RecipeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            InvDetailDTO savedSumition = itemSumitionService.Save(request.getRecipe(), user);
            return Response.status(Response.Status.CREATED).entity(savedSumition).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to create item summation: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Update item summation
     * PUT /api/recipe/itemsumition/{id}
     */
    @Transactional
    @Path("/itemsumition/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateItemSumition(
            @PathParam("id") Integer id,
            RecipeRequest request) {
        try {
            InvDetailDTO sumition = request.getRecipe();
            sumition.setId(id);

            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            InvDetailDTO updatedSumition = itemSumitionService.Save(sumition, user);
            return Response.ok(updatedSumition).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to update item summation: " + e.getMessage()))
                    .build();
        }
    }

    /**
     * Delete item summation
     * POST /api/recipe/itemsumition/delete
     */
    @Transactional
    @POST
    @Path("/itemsumition/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response deleteItemSumition(RecipeRequest request) {
        try {
            IsagUser user = new IsagUser();
            user.setId(request.getUserId());

            itemSumitionService.delete(request.getRecipe(), user);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Item summation deleted successfully");

            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(createErrorResponse("Failed to delete item summation: " + e.getMessage()))
                    .build();
        }
    }

    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", message);
        return error;
    }

    // Request DTO
    public static class RecipeRequest {
        private InvDetailDTO recipe;
        private Integer userId;

        public InvDetailDTO getRecipe() {
            return recipe;
        }

        public void setRecipe(InvDetailDTO recipe) {
            this.recipe = recipe;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
}
