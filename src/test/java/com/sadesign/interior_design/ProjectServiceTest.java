package com.sadesign.interior_design;

import com.sadesign.interior_design.entity.Client;
import com.sadesign.interior_design.entity.Project;
import com.sadesign.interior_design.repository.ProjectRepository;
import com.sadesign.interior_design.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService;

    @Test
    public void testSaveAndRetrieveProject() {
        // Arrange
        Client client = new Client();
        client.setId(1L);
        client.setFirstName("Shanel");
        client.setLastName("Anthian");

        Project project = new Project();
        project.setId(1L);
        project.setName("Anthian Bedroom Remodel");
        project.setStatus("In Progress");
        project.setClient(client);

        when(projectRepository.save(any(Project.class))).thenReturn(project);
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        // Act
        Project saved = projectService.saveProject(project);
        Optional<Project> retrieved = projectService.findById(1L);

        // Assert
        assertNotNull(saved);
        assertTrue(retrieved.isPresent());
        assertEquals("Anthian Bedroom Remodel", retrieved.get().getName());
        assertEquals("In Progress", retrieved.get().getStatus());
        assertNotNull(retrieved.get().getClient());
        assertEquals("Shanel", retrieved.get().getClient().getFirstName());

        verify(projectRepository, times(1)).save(project);
        verify(projectRepository, times(1)).findById(1L);
    }

    @Test
    public void testFindAllProjects() {
        // Arrange
        Project project1 = new Project();
        project1.setName("Anthian Bedroom Remodel");
        project1.setStatus("In Progress");

        Project project2 = new Project();
        project2.setName("Kitchen Renovation");
        project2.setStatus("Planning");

        when(projectRepository.findAll()).thenReturn(Arrays.asList(project1, project2));

        // Act
        List<Project> projects = projectService.findAllProjects();

        // Assert
        assertNotNull(projects);
        assertEquals(2, projects.size());
        assertEquals("Anthian Bedroom Remodel", projects.get(0).getName());
        assertEquals("Kitchen Renovation", projects.get(1).getName());

        verify(projectRepository, times(1)).findAll();
    }
}