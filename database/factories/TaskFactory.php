<?php

namespace Database\Factories;

use Illuminate\Database\Eloquent\Factories\Factory;

/**
 * @extends \Illuminate\Database\Eloquent\Factories\Factory<\App\Models\Task>
 */
class TaskFactory extends Factory
{
    /**
     * Define the model's default state.
     *
     * @return array<string, mixed>
     */
    public function definition(): array
    {
        return [
            'title' => fake()->sentence(), // Génère un titre de 3 mots
            'description' => fake()->paragraph(), // Génère une description
            'is_completed' => fake()->boolean(20), // Génère un booléen aléatoire
        ];
    }
}
