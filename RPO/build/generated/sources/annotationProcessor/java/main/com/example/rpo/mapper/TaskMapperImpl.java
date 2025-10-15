package com.example.rpo.mapper;

import com.example.rpo.dto.ProjectDTO;
import com.example.rpo.dto.TaskDTO;
import com.example.rpo.model.Project;
import com.example.rpo.model.Task;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-14T18:54:59+0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class TaskMapperImpl implements TaskMapper {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private ProjectMapper projectMapper;

    @Override
    public TaskDTO toDto(Task task) {
        if ( task == null ) {
            return null;
        }

        TaskDTO taskDTO = new TaskDTO();

        taskDTO.setId( task.getId() );
        taskDTO.setName( task.getName() );
        taskDTO.setStatus( task.getStatus() );
        taskDTO.setUser( userMapper.toDto( task.getUser() ) );
        taskDTO.setProjects( projectMapper.toDtoList( task.getProjects() ) );

        return taskDTO;
    }

    @Override
    public Task toEntity(TaskDTO taskDTO) {
        if ( taskDTO == null ) {
            return null;
        }

        Task task = new Task();

        task.setId( taskDTO.getId() );
        task.setName( taskDTO.getName() );
        task.setStatus( taskDTO.getStatus() );
        task.setUser( userMapper.toEntity( taskDTO.getUser() ) );
        task.setProjects( projectDTOListToProjectList( taskDTO.getProjects() ) );

        return task;
    }

    @Override
    public List<TaskDTO> toDtoList(List<Task> tasks) {
        if ( tasks == null ) {
            return null;
        }

        List<TaskDTO> list = new ArrayList<TaskDTO>( tasks.size() );
        for ( Task task : tasks ) {
            list.add( toDto( task ) );
        }

        return list;
    }

    protected List<Project> projectDTOListToProjectList(List<ProjectDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Project> list1 = new ArrayList<Project>( list.size() );
        for ( ProjectDTO projectDTO : list ) {
            list1.add( projectMapper.toEntity( projectDTO ) );
        }

        return list1;
    }
}
