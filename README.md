# SuoMyth

> ** Work in Progress** - This project is currently under active development. Features and
> functionality may change as development continues.

A modern Kotlin Multiplatform app showcasing Finnish mythology through stories and poems, built with
Compose Multiplatform and Material 3 design.

## Screenshots

<div align="center">
  <img src="screenshots/story_card_view.png" alt="Story Card View" width="300"/>
  <img src="screenshots/story_detail_view.png" alt="Story Detail View" width="300"/>
</div>

*The app features a beautiful Material 3 design with rich imagery showcasing Finnish mythology
stories like "The Birth of the World and Väinämöinen"*

## Technologies Used

### **Core Framework**

- **Kotlin Multiplatform Mobile (KMP)** - Share business logic across platforms
- **Compose Multiplatform** - Modern declarative UI framework
- **Material 3 Design System** - Latest Material Design components and theming

## Data Architecture

** Important Note**: Currently, the app uses **simulated network data** stored as JSON files within
the application bundle. This approach allows for:

- **Rapid prototyping** without backend dependencies
- **Consistent demo experience** across all devices
- **Offline-first functionality** during development

The JSON data structure is designed to mirror real API responses, making the transition to actual
network calls seamless when backend services are implemented.

```
 Data Structure
├──  stories.json - Story metadata and content
├──  poems.json - Poem collection data
└──  Future: REST API integration planned
```
