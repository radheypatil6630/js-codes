#include <SDL.h>
//#include<iostream.h>
const int SCREEN_WIDTH = 640;
const int SCREEN_HEIGHT = 480;

SDL_Window* window = nullptr;
SDL_Renderer* renderer = nullptr;

void initSDL() {
    SDL_Init(SDL_INIT_VIDEO);
    window = SDL_CreateWindow("Book Animation", SDL_WINDOWPOS_UNDEFINED, SDL_WINDOWPOS_UNDEFINED, SCREEN_WIDTH, SCREEN_HEIGHT, SDL_WINDOW_SHOWN);
    renderer = SDL_CreateRenderer(window, -1, SDL_RENDERER_ACCELERATED);
}

void closeSDL() {
    SDL_DestroyRenderer(renderer);
    SDL_DestroyWindow(window);
    SDL_Quit();
}

void drawBook() {
    // Clear the screen
    SDL_SetRenderDrawColor(renderer, 255, 255, 255, 255);
    SDL_RenderClear(renderer);

    // Draw book cover
    SDL_SetRenderDrawColor(renderer, 255, 0, 0, 255);
    SDL_Rect bookCover = { 100, 150, 200, 250 };
    SDL_RenderFillRect(renderer, &bookCover);

    // Draw book pages
    SDL_SetRenderDrawColor(renderer, 255, 255, 255, 255);
    SDL_Rect leftPage = { 100, 150, 100, 250 };
    SDL_RenderFillRect(renderer, &leftPage);

    SDL_Rect rightPage = { 200, 150, 100, 250 };
    SDL_RenderFillRect(renderer, &rightPage);

    // Update screen
    SDL_RenderPresent(renderer);
}

int main(int argc, char* args[]) {
    initSDL();

    bool quit = false;
    SDL_Event e;

    while (!quit) {
        while (SDL_PollEvent(&e) != 0) {
            if (e.type == SDL_QUIT) {
                quit = true;
            }
        }

        drawBook();
    }

    closeSDL();
    return 0;
}
