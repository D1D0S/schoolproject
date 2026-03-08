<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Task;
use App\Http\Requests\StoreTaskRequest;

class TaskController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $tasks = Task::latest()->paginate(10);
        return response()->json([
            'statut' => 'succès',
            'message' => 'Liste des tâches récupérée avec succès !',
            'data' => $tasks
        ], 200 ); // 200 est le code de statut HTTP pour "OK"
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(StoreTaskRequest $request)
    {
        $request->validate([
            'title' => 'required|string|max:255',
            'description' => 'nullable|string',
            'is_completed' => 'boolean',
        ]);
        $task = Task::create([
            'title' => $request->title,
            'description' => $request->description,
            'is_completed' => $request->is_completed ?? false,
        ]);
        return response()->json([
            'statut' => 'succès',
            'message' => 'Tâche créée avec succès !',
            'data' => $task
        ]);
    }

    /**
     * Display the specified resource.
     */
    public function show(string $id)
    {
        $task = Task::find($id);
        if(!$task){
            return response()->json([
                'statut' => 'erreur',
                'message' => 'Tâche non trouvée !'
            ], 404);
        }
        return response()->json([
            'statut' => 'succès',
            'message' => 'Tâche récupérée avec succès !',
            'data' => $task
        ],200);
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, string $id)
    {
        $task =Task::find($id);
        if(!$task){
            return response()->json([
                'statut' => 'erreur',
                'message' => 'Tâche non trouvée !'
            ], 404);
        }
        $request->validate([
            'title' => 'sometimes|required|string|max:255',
            'description' => 'sometimes|nullable|string',
            'is_completed' => 'sometimes|boolean',
        ]);
        $task->update($request->all());
        return response()->json([
            'statut' => 'succès',   
            'message' => 'Tâche mise à jour avec succès !',
            'data' => $task
        ],200);
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(string $id)
    {
        $task = Task::find($id);
        if(!$task){
            return response()->json([
                'statut' => 'erreur',
                'message' => 'Tâche non trouvée !'
            ], 404);
        }
        $task->delete();
        return response()->json([
            'statut' => 'succès',
            'message' => 'Tâche supprimée avec succès !'
        ],200);
    }
}
